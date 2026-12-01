public class Employee {
    private String employeeId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private String designation;
    private String department;
    private String skills;
    private String about;

    public Employee(String employeeId, String fullName, String email, String phoneNumber, String designation,String department, String skills, String about) {

        this.employeeId = employeeId;
        this.fullName = fullName;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.designation = designation;
        this.department = department;
        this.skills = skills;
        this.about = about;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getAbout() {
        return about;
    }

    public void setAbout(String about) {
        this.about = about;
    }

    private String cleanSpaces(String value) {
        value = value.trim();
        String result = "";
        boolean previousWasSpace = false;

        for (int i = 0; i < value.length(); i++) {
            char ch = value.charAt(i);
            if (Character.isWhitespace(ch)) {
                if (!previousWasSpace) {
                    result += " ";
                }
                previousWasSpace = true;
            } else {
                result += ch;
                previousWasSpace = false;
            }
        }
        return result;
    }

    private int countWords(String value) {
        value = cleanSpaces(value);
        if (value.length() == 0)
            return 0;

        int count = 1;
        for (int i = 0; i < value.length(); i++) {
            if (value.charAt(i) == ' ')
                count++;
        }
        return count;
    }

    private String getInitials(String name) {
        name = cleanSpaces(name);
        if (name.length() == 0)
            return "";

        String initials = "" + name.charAt(0);
        for (int i = 1; i < name.length(); i++) {
            if (name.charAt(i - 1) == ' ') {
                initials += name.charAt(i);
            }
        }
        return initials.toUpperCase();
    }

    private String getFirstName(String name) {
        name = cleanSpaces(name);
        int space = name.indexOf(' ');
        return space == -1 ? name : name.substring(0, space);
    }

    private String getLastName(String name) {
        name = cleanSpaces(name);
        int space = name.lastIndexOf(' ');
        return space == -1 ? "" : name.substring(space + 1);
    }

    private String getMiddleName(String name) {
        name = cleanSpaces(name);
        int firstSpace = name.indexOf(' ');
        int lastSpace = name.lastIndexOf(' ');

        if (firstSpace == -1 || firstSpace == lastSpace) {
            return "";
        }
        return name.substring(firstSpace + 1, lastSpace);
    }

    private String getUsername(String cleanedEmail) {
        int at = cleanedEmail.indexOf('@');
        return at == -1 ? "" : cleanedEmail.substring(0, at);
    }

    private String getDomain(String cleanedEmail) {
        int at = cleanedEmail.indexOf('@');
        return at == -1 ? "" : cleanedEmail.substring(at + 1);
    }

    private String cleanPhone(String phone) {
        return phone.trim().replace("-", "").replace(" ", "");
    }

    private String firstSkill(String skillList) {
        skillList = skillList.trim();
        int comma = skillList.indexOf(',');
        return (comma == -1 ? skillList : skillList.substring(0, comma)).trim();
    }

    private String lastSkill(String skillList) {
        skillList = skillList.trim();
        int comma = skillList.lastIndexOf(',');
        return (comma == -1 ? skillList : skillList.substring(comma + 1)).trim();
    }

    private int countSkills(String skillList) {
        skillList = skillList.trim();
        if (skillList.length() == 0)
            return 0;

        int count = 1;
        for (int i = 0; i < skillList.length(); i++) {
            if (skillList.charAt(i) == ',')
                count++;
        }
        return count;
    }

    private boolean knowsSkill(String skillList, String target) {
        int start = 0;
        skillList = skillList.trim();

        while (start < skillList.length()) {
            int comma = skillList.indexOf(',', start);
            String skill;

            if (comma == -1) {
                skill = skillList.substring(start).trim();
                return skill.equalsIgnoreCase(target);
            } else {
                skill = skillList.substring(start, comma).trim();
                if (skill.equalsIgnoreCase(target))
                    return true;
                start = comma + 1;
            }
        }
        return false;
    }

    private String formattedSkills(String skillList) {
        return skillList.trim().replace(",", " | ");
    }

    private String getEmployeeCode() {
        String id = employeeId.trim();
        if (id.length() < 3)
            return id;

        String prefix = id.substring(0, 3);
        String digits = "";

        for (int i = 0; i < id.length(); i++) {
            char ch = id.charAt(i);
            if (Character.isDigit(ch))
                digits += ch;
        }

        if (digits.length() < 4)
            return prefix + digits;
        return prefix + digits.substring(digits.length() - 4);
    }

    public String getEmployeeType() {
        return "Employee";
    }

    public void displayStringAnalysis() {
        String name = cleanSpaces(fullName);
        String cleanedEmail = email.trim().toLowerCase();
        String phone = cleanPhone(phoneNumber);
        String cleanDesignation = designation.trim();
        String cleanSkills = skills.trim();
        String cleanAbout = about.trim();
        String domain = getDomain(cleanedEmail);

        System.out.println("\n========== STRING ANALYSIS ==========");

        System.out.println("\n\n\n--- Name Processing ---");
        System.out.println("Clean Name: " + name);
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
        System.out.println("Length: " + name.length());
        System.out.println("First Character: " + name.charAt(0));
        System.out.println("Last Character: " + name.charAt(name.length() - 1));
        System.out.println("First Name: " + getFirstName(name));
        System.out.println("Middle Name: " + (getMiddleName(name).isEmpty() ? "None" : getMiddleName(name)));
        System.out.println("Last Name: " + getLastName(name));
        System.out.println("Word Count: " + countWords(name));
        System.out.println("Initials: " + getInitials(name));

        System.out.println("\n\n\n--- Email Processing ---");
        System.out.println("Clean Email: " + cleanedEmail);
        System.out.println("Position of @: " + cleanedEmail.indexOf('@'));
        System.out.println("Username: " + getUsername(cleanedEmail));
        System.out.println("Domain: " + domain);
        System.out.println("Contains @: " + cleanedEmail.contains("@"));
        System.out.println("Ends with .com: " + cleanedEmail.endsWith(".com"));
        System.out.println("Belongs to example.com: " + domain.equals("example.com"));
        System.out.println("Domain equals example.com (ignore case): " +
                domain.equalsIgnoreCase("example.com"));

        System.out.println("\n\n\n--- Phone Processing ---");
        System.out.println("Clean Phone: " + phone);
        System.out.println("Length: " + phone.length());
        System.out.println("First Three Digits: " +
                (phone.length() >= 3 ? phone.substring(0, 3) : "Not available"));
        System.out.println("Last Four Digits: " +
                (phone.length() >= 4 ? phone.substring(phone.length() - 4) : "Not available"));

        boolean allDigits = true;
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) {
                allDigits = false;
                break;
            }
        }
        System.out.println("Exactly 10 digits: " + (phone.length() == 10 && allDigits));

        System.out.println("\n\n\n--- Designation Processing ---");
        System.out.println("Uppercase: " + cleanDesignation.toUpperCase());
        System.out.println("Lowercase: " + cleanDesignation.toLowerCase());
        System.out.println("Starts with Software: " + cleanDesignation.startsWith("Software"));
        System.out.println("Ends with Engineer: " + cleanDesignation.endsWith("Engineer"));
        System.out.println("Contains Engineer: " + cleanDesignation.contains("Engineer"));
        System.out.println("Hyphenated: " + cleanDesignation.replace(" ", "-"));

        System.out.println("\n\n\n--- Skills Processing ---");
        System.out.println("Knows Java: " + knowsSkill(cleanSkills, "Java"));
        System.out.println("Knows React: " + knowsSkill(cleanSkills, "React"));
        System.out.println("Knows Python: " + knowsSkill(cleanSkills, "Python"));
        System.out.println("First comma position: " + cleanSkills.indexOf(','));
        System.out.println("First Skill: " + firstSkill(cleanSkills));
        System.out.println("Last Skill: " + lastSkill(cleanSkills));
        System.out.println("Number of Skills: " + countSkills(cleanSkills));
        System.out.println("Formatted Skills: " + formattedSkills(cleanSkills));

        System.out.println("\n\n\n--- About / Resume Processing ---");
        System.out.println("Length: " + cleanAbout.length());
        System.out.println("Word Count: " + countWords(cleanAbout));
        System.out.println("Contains Java: " + cleanAbout.contains("Java"));
        System.out.println("Contains Python: " + cleanAbout.contains("Python"));
        System.out.println("Replace Java: " + cleanAbout.replace("Java", "Full Stack Java"));
        System.out.println("Uppercase: " + cleanAbout.toUpperCase());
        System.out.println("First 30 Characters: " + cleanAbout.substring(0, Math.min(30, cleanAbout.length())));

        System.out.println("\n\n\n--- Employee ID Processing ---");
        System.out.println("Starts with EMP: " + employeeId.startsWith("EMP"));
        System.out.println("Prefix: " + (employeeId.length() >= 3 ? employeeId.substring(0, 3) : employeeId));
        System.out.println("Numeric Portion: " + employeeId.replace("EMP", ""));
        System.out.println("ID Length: " + employeeId.length());
        System.out.println("New Employee Code: " + getEmployeeCode());
        System.out.println("=====================================");
    }

    public void displayProfile() {
        String name = cleanSpaces(fullName);
        String cleanedEmail = email.trim().toLowerCase();
        String phone = cleanPhone(phoneNumber);

        System.out.println("\n\n========== EMPLOYEE PROFILE ==========");
        System.out.println("Employee Type   : " + getEmployeeType());
        System.out.println("Employee ID     : " + employeeId);
        System.out.println("Name            : " + name);
        System.out.println("Initials        : " + getInitials(name));
        System.out.println("Email           : " + cleanedEmail);
        System.out.println("Email Username  : " + getUsername(cleanedEmail));
        System.out.println("Email Domain    : " + getDomain(cleanedEmail));
        System.out.println("Phone           : " + phone);
        System.out.println("Designation     : " + designation.trim());
        System.out.println("Department      : " + department.trim().toUpperCase());
        System.out.println("Skills          : " + formattedSkills(skills));
        System.out.println("About           : " + about.trim());
        System.out.println("New Employee Code: " + getEmployeeCode());
        System.out.println("======================================");
    }
}

class Main {
    public static void main(String[] args) {
        Employee employee = new Employee(
                "EMP20261025",
                "  Rahul Kumar Sharma  ",
                " Rahul.Sharma@Example.COM ",
                "98765-43210",
                "Software Engineer",
                "Java Development",
                "Java, Spring Boot, SQL, React, Docker",
                "Java developer with experience in building scalable web applications");

        employee.displayStringAnalysis();
        employee.displayProfile();
    }
}
