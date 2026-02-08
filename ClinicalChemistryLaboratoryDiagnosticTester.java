import java.util.Scanner;
public class ClinicalChemistryLaboratoryDiagnosticTester {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        ChemistryLaboratoryDiagnostic diagnostic = new ChemistryLaboratoryDiagnostic();

        boolean isRunning = true;
        System.out.println("\n====PATIENT INFORMATION SYSTEM====");
        System.out.print("Name of patient: ");
        diagnostic.setFname(scanner.nextLine());
        System.out.print("Age: ");
        diagnostic.setAge(scanner.nextInt());
        scanner.nextLine();
        System.out.print("Enter Sex (M/F or Male or Female): ");
        diagnostic.setSex(scanner.nextLine());
        System.out.print("Enter Address (Province/Municipality): ");
        diagnostic.setAddress(scanner.nextLine());

        while (isRunning) {
            System.out.println("\n====Clinical Chemistry laboratory Diagnostic====");
            System.out.println("1. Fasting Blood Sample (FBS) ");
            System.out.println("2. RBS ");
            System.out.println("3. Total Cholesterol ");
            System.out.println("4. HDL ");
            System.out.println("5. LDL ");
            System.out.println("6. Triglycerides ");
            System.out.println("7. Creatinine ");
            System.out.println("8. Uric Acid ");
            System.out.println("9. BUN ");  
            System.out.println("10. AST/SGOT ");
            System.out.println("11. ALT/SGPT ");
            System.out.println("12. Sodium");
            System.out.println("13. Potassium ");
            System.out.println("14. Chloride ");
            System.out.println("15. TCalcium ");
            System.out.println("16. iCalcium ");
            System.out.println("16. Exit ");
            System.out.print("Enter 1-16: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                while(true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine();
                    diagnostic.ShowComputationFBS();

                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response1 = scanner.nextInt();
                    if (response1 == 1) {
                        continue;
                    } else if (response1 == 2) {
                        System.out.println("Returning to the main menu");
                        break;
                    }

                }

            } else if (choice == 2 ) {
                while (true){
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    diagnostic.ShowComputationRBS();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response2 = scanner.nextInt();
                    if (response2 == 1) {
                        continue;
                    } else if (response2 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 3) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine();
                    diagnostic.ShowComputationCholesterol();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response3 = scanner.nextInt();
                    if (response3 == 1) {
                        continue;
                    } else if (response3 == 2 ){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 4) {
                while (true) {
                    System.out.print("Enter Sex (M/F or Male or Female): ");
                    diagnostic.setSex(scanner.nextLine().trim());

                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(Double.parseDouble(scanner.nextLine()));
    

                    diagnostic.ShowComputationHDL();

                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response4 = scanner.nextInt();
                    scanner.nextLine();

                    if (response4 == 1) {
                        continue;
                    } else if (response4 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 5) {
                while (true) {
                    System.out.print("Enter Cholesterol: ");
                    diagnostic.setTC(scanner.nextDouble());
                    scanner.nextLine();

                    System.out.print("Enter HDL: ");
                    diagnostic.setHdl(scanner.nextDouble());
                    scanner.nextLine();

                    System.out.print("Enter Tryglycerides: ");
                    diagnostic.setTG(scanner.nextDouble());
                    scanner.nextLine();

                    diagnostic.ShowComputationLDL();

                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response (1-2): ");
                    int response5 = scanner.nextInt();
                    if (response5 == 1) {
                        continue;
                    } else if (response5 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 6) {
                while (true) {
                    System.out.print("Enter Sex (M/F or Male or Female): ");
                    diagnostic.setSex(scanner.nextLine().trim());
                    scanner.nextLine();

                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());

                    diagnostic.ShowComputationTriglycerides();

                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 7) {
                while (true) {
                    System.out.print("Enter Sex (M/F or Male or Female): ");
                    diagnostic.setSex(scanner.nextLine().trim());

                    System.out.print("Enter Value: ");
                    diagnostic.setMgVal(scanner.nextDouble());
                    scanner.nextLine();

                    diagnostic.showComputationCreatinine();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 8) {
                while (true) {
                    System.out.print("Enter Sex (M/F or Male or Female): ");
                    diagnostic.setSex(scanner.nextLine().trim());

                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine();

                    diagnostic.ShowComputationUricAcid();

                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 9) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine();

                    diagnostic.ShowComputationBUN();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 10) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationAST_SGOT();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 11) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationALT_SGPT();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 12) {
                while (true) {
                    System.out.println();
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble()); 
                    scanner.nextLine();
                    diagnostic.ShowComputationSodium();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }

                }

            } else if (choice == 13) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationPotassium();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 14) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationChloride();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 15 ) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationTCalcium();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 16) {
                while (true) {
                    System.out.print("Enter Value: ");
                    diagnostic.setMmoVal(scanner.nextDouble());
                    scanner.nextLine(); 
                    diagnostic.ShowComputationIonizedCalcium();
                    System.out.println("\nReattempt Test? ");
                    System.out.println("1. Yes");
                    System.out.println("2. No");
                    System.out.print("Enter Response: ");
                    int response6 = scanner.nextInt();
                    if (response6 == 1) {
                        continue;
                    } else if (response6 == 2){
                        System.out.println("Returning to the main menu");
                        break;
                    }
                }

            } else if (choice == 17) {
                System.out.println("Exiting the program. Goodbye!");
                isRunning = false;
            } else {
                System.out.println("Invalid Input: (Please Enter Numbers 1-16 or 17 To Exit the program!");
            }


                















        } 

        scanner.close();
    }
}