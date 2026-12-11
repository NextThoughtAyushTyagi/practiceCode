package com.practice;

import ch.qos.logback.core.joran.conditional.ThenAction;
import com.practice.MultiThreading.DocumentGenerationTask;
import com.practice.MultiThreading.LoanProcessingTask;
import com.practice.patterns.Adaptor.ExternalPaymentGateway;
import com.practice.patterns.Adaptor.PaymentGatewayAdapter;
import com.practice.patterns.Builder.Student;
import com.practice.patterns.ChainOfResponsibility.CustomerValidator;
import com.practice.patterns.ChainOfResponsibility.IncomeValidator;
import com.practice.patterns.ChainOfResponsibility.LoanHandler;
import com.practice.patterns.ChainOfResponsibility.PanValidationHandler;
import com.practice.patterns.Decorator.BasicCoffee;
import com.practice.patterns.Decorator.Coffee;
import com.practice.patterns.Decorator.MilkDecorator;
import com.practice.patterns.Decorator.WhippedDecorator;
import com.practice.patterns.Factory.ExcelReportGenerator;
import com.practice.patterns.Factory.PdfReportGenerator;
import com.practice.patterns.Factory.ReportGenerator;
import com.practice.patterns.Observer.EmailObserver;
import com.practice.patterns.Observer.LoanApplication;
import com.practice.patterns.Observer.LoanObserver;
import com.practice.patterns.Observer.SmsObserver;
import com.practice.patterns.Proxy.*;
import com.practice.patterns.Singleton.ConfigurationManager;
import com.practice.patterns.Strategy.Addition;
import com.practice.patterns.Strategy.Calculator;
import com.practice.patterns.Strategy.Multiplication;
import com.practice.patterns.Template.LoanEligibilityStep;
import com.practice.patterns.Template.LoanProcessingStep;
import com.practice.patterns.Template.LoanValidationStep;
import com.practice.patterns.Template.LoanWorkFlow;

import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

public class PracticeCode {

    public static void main(String[] args) {

//        String input = "abbcd";
//        new PracticeCode().findFirstNonRepeatingCharacter(input);
//        new PracticeCode().findFirstNonRepeatingCharacterUsingIntegerArray(input);
//        new PracticeCode().singleton();
//        new PracticeCode().singletonWithThreadSafety();
//        new PracticeCode().adaptorPattern();
//        new PracticeCode().observerPattern();
//        new PracticeCode().decoratorPattern();
//        new PracticeCode().templatePattern();
//        new PracticeCode().chainOfResponsibilityPattern();
//        new PracticeCode().proxyPattern();
//        new PracticeCode().proxyPatternJdkDynamixProxy();
//        new PracticeCode().virtualProxy();
//        new PracticeCode().remoteProxy();
        new PracticeCode().testThreads();
    }

    public void testThreads() {
        LoanProcessingTask loanProcessingTask = new LoanProcessingTask();
        DocumentGenerationTask documentGenerationTask = new DocumentGenerationTask();
        Thread documentGenerationThread = new Thread(documentGenerationTask);
        Thread lambdaThread = new Thread(() -> {
            try {
                System.out.println("Thread is going to sleep for 4 seconds ...");
                Thread.sleep(4000);
                System.out.println("Thread is active again...");
            } catch (InterruptedException interruptedException) {
                interruptedException.getStackTrace();
            }
        });
        loanProcessingTask.start();
        documentGenerationThread.start();
        lambdaThread.start();
    }

    public void remoteProxy() {
        CreditBureauScore creditBureauScore = new RemoteCreditBureauProxy("/fetchBureauScore");
        LoanService loanService = new LoanService(creditBureauScore);
        loanService.evaluateLoan("ABjhdodf838djfsf8");
    }

    public void virtualProxy() {
        LoanDocument loanDocument = new LoanDocumentProxy("MyDocument");
        loanDocument.display();
        loanDocument.display();
    }

    public void proxyPattern() {
        CreditBureau realCreditBureau = new RealCreditBureau();
        CreditBureau proxyBureau = new CreditBureauProxy(realCreditBureau);
        proxyBureau.fetchCreditScore("ABchd7833");
    }

    public void proxyPatternJdkDynamixProxy() {
        CreditBureau realCreditBureau = new RealCreditBureau();
        CreditBureau proxyBureau = (CreditBureau) Proxy.newProxyInstance(CreditBureau.class.getClassLoader(), new Class<?>[]{CreditBureau.class}, new CreditBureauInvocationHandler(realCreditBureau));
        proxyBureau.fetchCreditScore("Abck374");

    }

    public void chainOfResponsibilityPattern() {
        LoanHandler customerValidator = new CustomerValidator();
        LoanHandler panValidationHandler = new PanValidationHandler();
        LoanHandler incomeValidator = new IncomeValidator();
        customerValidator.setNextHandler(panValidationHandler);
        panValidationHandler.setNextHandler(incomeValidator);
        com.practice.patterns.ChainOfResponsibility.LoanApplication loanApplication =
                new com.practice.patterns.ChainOfResponsibility.LoanApplication("Radha Madhav", "", 3.26);
        boolean approved = customerValidator.handle(loanApplication);
        if (approved) {
            System.out.println("All validations completed successfully.");
        } else {
            System.out.println("Loan application validation failed.");
        }
    }

    public void templatePattern() {

        LoanWorkFlow educationLoanWorkFlow = new LoanWorkFlow(List.of(new LoanEligibilityStep(), new LoanValidationStep()));
        System.out.println("Education Work Flow ------");
        educationLoanWorkFlow.execute();
        System.out.println(" ");
        System.out.println("Home Loan Work Flow ------");
        LoanWorkFlow homeLoanWorkFlow = new LoanWorkFlow(List.of(new LoanValidationStep(), new LoanEligibilityStep()));
        homeLoanWorkFlow.execute();
        System.out.println(" ");

    }

    public void decoratorPattern() {

        Coffee coffee = new BasicCoffee();
        System.out.println("Basic Coffee : " + coffee.getCost());
        System.out.println("Basic Coffee : " + coffee.getDescription());
        coffee = new MilkDecorator(coffee);
        System.out.println("Milk Coffee : " + coffee.getCost());
        System.out.println("Milk Coffee : " + coffee.getDescription());
        coffee = new WhippedDecorator(coffee);
        System.out.println("Whipped Coffee : " + coffee.getCost());
        System.out.println("Whipped Coffee : " + coffee.getDescription());

    }

    public void observerPattern() {
        LoanApplication loanApplication = new LoanApplication();
        LoanObserver emailObserver = new EmailObserver();
        LoanObserver smsObserver = new SmsObserver();

        loanApplication.addObserver(emailObserver);
        loanApplication.addObserver(smsObserver);

        loanApplication.approve("LN10098355");

    }

    public void adaptorPattern() {
        ExternalPaymentGateway externalPaymentGateway = new ExternalPaymentGateway();
        PaymentGatewayAdapter paymentGatewayAdapter = new PaymentGatewayAdapter(externalPaymentGateway);
        paymentGatewayAdapter.pay(45.00);
    }

    public void strategyPattern() {
        Calculator calculatorAdd = new Calculator(new Addition());
        Calculator calculatorMul = new Calculator(new Multiplication());
        System.out.println("Add : " + calculatorAdd.calculate(10, 12));
        System.out.println("Mul : " + calculatorMul.calculate(10, 12));
    }

    public void factoryPattern() {
        ReportGenerator excelReportGenerator = new ExcelReportGenerator();
        ReportGenerator pdfReportGenerator = new PdfReportGenerator();
        excelReportGenerator.generateReport();
        pdfReportGenerator.generateReport();
    }

    public void builderPattern() {
        Student student = new Student.Builder(1, "Radha").rollNo(3).build();
        System.out.println(student.id + " - " + student.name);
    }


    public void singleton() {
        ConfigurationManager configurationManager1 = ConfigurationManager.getInstance();
        ConfigurationManager configurationManager2 = ConfigurationManager.getInstance();

        if (configurationManager1 == configurationManager2) {
            System.out.println("Same Manager");
        }
    }

    public void singletonWithThreadSafety() {
        Thread thread1 = new Thread(() -> {
            ConfigurationManager configurationManager = ConfigurationManager.getInstance();
            System.out.println("configurationManager  1 : " + configurationManager);
        });

        Thread thread2 = new Thread(() -> {
            ConfigurationManager configurationManager = ConfigurationManager.getInstance();
            System.out.println("configurationManager  1 : " + configurationManager);
        });

        thread1.start();
        thread2.start();
    }

    public Character findFirstDuplicate(String input) {
        Character firstDuplicate = null;
        HashSet<Character> characterHashSet = new HashSet<>();
        for (Character character : input.toCharArray()) {
            if (!characterHashSet.add(character)) {
                System.out.println("first duplicate is : " + character);
                return character;
            }
        }

        return firstDuplicate;
    }

    public Character findFirstNonRepeatingCharacterUsingIntegerArray(String providedString) {
        if (providedString == null || providedString.equals("")) {
            System.out.println("Please provide valid String");
            return null;
        }
        char[] chars = providedString.toCharArray();
        Character firstNonRepeatingCharacter = null;
        int[] characterIntegerArray = new int[128];
        for (char c : chars) {
            c = Character.toLowerCase(c);
            characterIntegerArray[c]++;
        }
        for (char c : chars) {
            char normalized = Character.toLowerCase(c);
            if (characterIntegerArray[normalized] == 1) {
                firstNonRepeatingCharacter = c;
                break;
            }
        }
        System.out.println("First not repeating character is : " + firstNonRepeatingCharacter);
        return firstNonRepeatingCharacter;
    }

    public Character findFirstNonRepeatingCharacter(String providedString) {
        if (providedString == null || providedString.equals("")) {
            System.out.println("Please provide valid String");
            return null;
        }
        char[] chars = providedString.toCharArray();
        Character firstNonRepeatingCharacter = null;
        Map<Character, Integer> hashMap = new HashMap<>();

        for (char c : chars) {
            c = Character.toLowerCase(c);
            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);
        }
        for (char c : chars) {
            char normalized = Character.toLowerCase(c);
            if (hashMap.get(normalized) == 1) {
                firstNonRepeatingCharacter = c;
                break;
            }
        }
        System.out.println("First not repeating character is : " + firstNonRepeatingCharacter);
        return firstNonRepeatingCharacter;
    }

}
