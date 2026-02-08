public class ChemistryLaboratoryDiagnostic {
    private double mmoValue;
    private double mgValue;
    private String testType;
    private double result;
    private String sex;
    private double tc;
    private double hdl;
    private double tg;
    private String fname;
    private String Sex;
    private String Address;
    private int age;


    public void setFname(String fname){
        this.fname = fname;
    }

    public void setAge(int age){ 
        this.age = age;
    }

    public void setAddress(String Address) {
        this.Address = Address;
    }



    
    public void setTC(double tc) {
        this.tc = tc;
    }

    public void setHdl(double hdl) {
        this.hdl = hdl;
    }

    public void setTG(double tg) {
        this.tg = tg;
    }

    public void setTestType(String testType) {
        this.testType = testType;
    }

    public String getTestType() {
        return testType;
    }

    public double getResult() {
        return result;
    }

    public void setMgVal(double mgValue) {
        this.mgValue = mgValue;
    }

    public void setMmoVal(double mmoValue) {
        this.mmoValue = mmoValue;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public void ShowComputationFBS() {
        double result = mmoValue * 18.0;
        String status;
        if (result <= 74){
            status = "HYPOGLYCEMIA";
        } else if (result <=99) {
            status = "NORMAL";
        } else if (result <=125){
            status = "PREDIABETES";
        } else {
            status = "DIABETES";
        }
        System.out.println("\n====================FBS TEST=====================");
        System.out.println("Range: 74-100");
        System.out.println("Value (mg/dl): " + String.format("%.2f", result));
        System.out.println("Status: " + status);
    }

    public void ShowComputationRBS() {
        double result = mmoValue / 18.0;
        String status;
        if (result < 140) {
            status = "NORMAL";
        } else if (result <= 199) { 
            status = "PREDIABETES";
        } else {
            status = "DIABETES";
        }
        System.out.println("\n====================RBS TEST=====================");
        System.out.println("Value (mmol/L): " + String.format("%.2f", result));
        System.out.println("Status: " + status);
    }

    public void ShowComputationCholesterol() {
        double result = mmoValue * 38.67;
        String status = "";
        if (result < 150) {
            status = "Desirable";
        } else if (result >= 150 && result < 200 ) {
            status = "Borderline High";
        } else {
            status = "High";
        }
        System.out.println("\n===============Total Cholesterol Test=================");
        System.out.println("Range: 150-200");
        System.out.println("Value (mg/dL): " + String.format("%.2f", result));
        System.out.println("Status: " + status);

    }

    public void ShowComputationHDL(){
        if (sex == null || sex.trim().isEmpty()) {
            System.out.println("ERROR: Sex not entered.");
            return;
        }

        double result = mmoValue * 38.67;
        String status = "";
        
        if(sex.equalsIgnoreCase("Male") || sex.equalsIgnoreCase("M")) {
            if (result < 40) {
                status = "Low";
            } else if (result < 60) {
                status = "Good";
            } else {
                status = "High";
            }

            System.out.println("Range: 35-80 ");

        } 
        if (sex.equalsIgnoreCase("Female") || sex.equalsIgnoreCase("F")){
            if (result < 42) {
                status = "Low";
            } else if (result <= 88) {
                status = "Good";
            } else {
                status = "High";
            } 

            System.out.println("Range: 42-88 ");
        } 
    System.out.println("\n=====================HDL Test========================");
    System.out.println("Value (mg/dL): " + String.format("%.2f", result));
    System.out.println("Status: " + status);

    }


    public void ShowComputationLDL() {
        double TC_mgDL = tc * 38.67;
        double HDL_mgDL = hdl * 38.67;
        double TG_mgDL = tg * 88.57;

        double LDL_mgDL = TC_mgDL - HDL_mgDL - (TG_mgDL / 5);

        String status;

        if (LDL_mgDL < 50) status = "Low";
        else if (LDL_mgDL <=130) status = " Normal";
        else status = "High";
        System.out.println("\n===============LDL Test Result================");
        System.out.println("\nLDL (mg/dL): " + String.format("%.2f", LDL_mgDL));
        System.out.println("Status: " + status);
    }

    public void ShowComputationTriglycerides(){
        double result = mmoValue * 88.57;
        String status = "";

        if(sex.equalsIgnoreCase("Male") || sex.equalsIgnoreCase("M")) {
            if (result < 60) status = "Low";
            else if (result <= 165) status = "Normal";
            else status = "High";

            System.out.println("Range: 60-165 ");

        } else if (sex.equalsIgnoreCase("Female") || sex.equalsIgnoreCase("F")) {
            if (result < 40) status = "Low";
            else if (result < 140) status = "Normal";
            else status = "High";

            System.out.println("Range: 40-140 ");
        }

        System.out.println("\n============Triglycerides Test===============");
        System.out.println("\nTriglycerides (mg/dL): " + String.format("%.2f", result));
        System.out.println("Status: " + status );
    }


    public void showComputationCreatinine() {
        double result = mgValue / 88.4;
        String status = "";

        if (sex.equalsIgnoreCase("Male") || sex.equalsIgnoreCase("M")) {
            if (result < 0.9) status = "Low";
            else if (result <= 1.3 ) status = "Normal";
            else status = "High";

        } else if (sex.equalsIgnoreCase("Female") || sex.equalsIgnoreCase("F")) {
            if (result < 0.6) status = "Low";
            else if (result <= 1.2 ) status = "Normal";
            else status = "High";
        }
        System.out.println("\n============Creatinine Test===============");
        System.out.println("\nCreatinine Test (mg/dL): " + String.format("%.2f", result));
        System.out.println("Status: " + status );
    }

    public void ShowComputationUricAcid() {
        double result = mmoValue * 16.81;
        String status = "";
        if (sex.equalsIgnoreCase("Male") || sex.equalsIgnoreCase("M")) {
            if (result < 3.4) status = "Low";
            else if (result <= 7.0) status = "Normal";
            else status = "High";
        } else if (sex.equalsIgnoreCase("Female") || sex.equalsIgnoreCase("F")) {
            if (result < 2.4) status = "Low";
            else if (result <= 6.0) status = "Normal";
            else status = "High";
        }
        System.out.println("\n============Uric Acid Test===============");
        System.out.println("\nUric Acid (mg/dL): " + String.format("%.2f", result));
        System.out.println("Status: " + status );
    }

    public void ShowComputationBUN() {
        double result = mmoValue * 2.8;
        String status = "";
        if (result < 7) status = "Low";
        else if (result <= 20) status = "Normal";
        else status = "High";

        System.out.println("\n============BUN Test===============");
        System.out.println("\nBUN (mg/dL): " + String.format("%.2f", result));
        System.out.println("Status: " + status );
    }

    public void ShowComputationAST_SGOT() {
        double result = mmoValue * 38.67;
        String status = "";
        if (result < 10) status = "Low";
        else if (result <= 40) status = "Normal";
        else status = "High";

        System.out.println("\n============AST/SGOT Test===============");
        System.out.println("\nAST/SGOT (U/L): " + String.format("%.2f", result));
        System.out.println("Status: " + status );
    
    }
    
        public void ShowComputationALT_SGPT() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 7) status = "Low";
            else if (result <= 56) status = "Normal";
            else status = "High";
    
            System.out.println("\n============ALT/SGPT Test===============");
            System.out.println("\nALT/SGPT (U/L): " + String.format("%.2f", result));
            System.out.println("Status: " + status );
        }

        public void ShowComputationSodium() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 135) status = "Low";
            else if (result <= 145) status = "Normal";
            else status = "High";
    
            System.out.println("\n============Sodium Test===============");
            System.out.println("\nSodium (mmol/L): " + String.format("%.2f", result));
            System.out.println("Status: " + status );
        }

        public void ShowComputationPotassium() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 3.5) status = "Low";
            else if (result <= 5.0) status = "Normal";
            else status = "High";
    
            System.out.println("\n============Potassium Test===============");
            System.out.println("\nPotassium (mmol/L): " + String.format("%.2f", result));
            System.out.println("Status: " + status );
        }

        public void ShowComputationChloride() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 98) status = "Low";
            else if (result <= 106) status = "Normal";
            else status = "High";
    
            System.out.println("\n============Chloride Test===============");
            System.out.println("\nChloride (mmol/L): " + String.format("%.2f", result));
            System.out.println("Status: " + status );
        }

        public void ShowComputationTCalcium() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 8.5) status = "Low";
            else if (result <= 10.2) status = "Normal";
            else status = "High";
    
            System.out.println("\n============Total Calcium Test===============");
            System.out.println("\nTotal Calcium (mg/dL): " + String.format("%.2f", result));
            System.out.println("Status: " + status );
        }

        public void ShowComputationIonizedCalcium() {
            double result = mmoValue * 38.67;
            String status = "";
            if (result < 4.5) status = "Low";
            else if (result <= 5.6) status = "Normal";
            else status = "High";
    
            System.out.println("\n============Ionized Calcium Test===============");
            System.out.println("\nIonized Calcium (mg/dL): " + String.format("%.2f", result));
            System.out.println("Status: " + status );

        }






}