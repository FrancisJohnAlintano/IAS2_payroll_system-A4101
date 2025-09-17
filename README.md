# Terminal Assessment: MotorPH Payroll System Documentation

The MotorPH Payroll System significantly enhances company operations, especially within the finance department, by accurately calculating salaries for employee payslips. This precise calculation ensures that employees are compensated correctly and efficiently.

# Features
* Employee Information Management
* Time and Attendance Tracking
* Salary Calculation
* Administrator Roles
* Employee Self-Service Portal

# Getting Started
This tutorial teaches you to use the system on your end. You'll create your own copy of our system.

# Pre-Requisites
### Hardware
* Device Type: Desktop or laptop
* Screen Resolution: A minimum screen resolution of 600 x 900 pixels
* Processor: Intel Core i5 or equivalent, or greater

### Software
* Git
* Java 21
* Windows / Mac OS



# Installation

```
Installing Git:

1. Visit the official Git website: https://git-scm.com/
2. Download the appropriate installer for your operating system (Windows, macOS, Linux).
3. Run the installer executable file.
4. Follow the installation wizard instructions:
   - Choose the installation directory.
   - Select components to install (leave the default options if unsure).
   - Choose the default editor used by Git (e.g., Nano, Vim, Notepad).
   - Select the appropriate path environment settings.
   - Choose HTTPS transport backend (unless you have specific requirements).
   - Configure line ending conversions (leave the default options if unsure).
   - Choose the terminal emulator for Git Bash (use MinTTY unless you have specific requirements).
5. Complete the installation process.
6. Open a terminal or command prompt and verify the Git installation by typing: git --version
```
```
Install Java 21

Java 21 is the latest version of the Java programming language. Follow these steps to install Java 21 on your system:

1. Visit the official Java website at https://www.oracle.com/java/technologies/javase-jdk15-downloads.html.
2. Download the Java Development Kit (JDK) for your operating system (Windows, macOS, or Linux) from the provided links.
3. Once the download is complete, locate the downloaded JDK installer file.
4. Run the installer and follow the on-screen instructions to install Java 21 on your system.
5. After the installation is complete, open a terminal or command prompt.
6. Type the following command to verify that Java 21 is installed: java --version
```

```
Download the application.
1. git clone https://github.com/jomariabejo/payroll_system
2. If you can't download the repository via git, then, visit https://github.com/jomariabejo/payroll_system and download the codebase.
Note: Only contributors who have been invited are able to copy this private repository.
```

# User Guide
This section will assist users in determining their level of system access, whether they have full access or read-only permissions.

# Login Procedure
* Execute the Main.java
* You can now view the login user interface.
  <br>
  <br>
  <br>
  <img src="docs/screenshots/Screenshot 2024-03-22 175138.png" alt="Example Image" width="600" height="400" />
  <br>
  <br>
  <br>
* Provide username and password
* You can check some users and password in our data source [Credentials](https://github.com/jomariabejo/payroII_system/blob/main/src/main/resources/com/example/payrollsystem/csv/UserCredentials.csv)
* You can check if employee has a higher system access levels like administrator on [System Access Level](https://github.com/jomariabejo/payroII_system/blob/e1c4a3d32acb1a69ce1bcdbc1ec8cbd54328d9c2/src/main/resources/com/example/payrollsystem/csv/RoleBasedAccessControl.csv).  
* Hit the login button
    * If the credentials are verified, you will access the employee self-service portal
    * Otherwise, access to the system is denied

# Employee
Employees can view their own information, before that they should be authenticated first.
* View Profile - You can accomplish this by clicking the "profile" option, which will display your information on the system.
    * Name
    * Birthday
    * Salary
        * Basic Salary
        * Gross Semi-monthly rate
        * Hourly Rate
* View Timesheet - Clicking timesheet will display your timesheet records in table form.
    * Able to Time-in
    * Able to Time-Out
* View Leave Request - The system will display your leave requests information when you click the "leave request" button.
    * Submit New Leave Request
    * Check Remaining Leave Request Balance 
* View Generated Payslips - You can check your generated payslips when you click the "payslip"
    * Check Payslip Breakdown
# HR Administrator
The HR admin is responsible for managing employee records, processing leave requests, and viewing employee timesheets.
* Employee Information Management
    * Create New Employee Record
    * Update Employee Record
    * Delete Employee Record
    * View Employee Record
* Attendance Management
    * View Employees Timesheet Records
* Leave Management
    * View Leave Requests
    * Approve/Disapprove leave request
# Payroll Administrator
Payroll administrator help workers who need to make changes, such moving addresses or adjusting withholding amounts, or who have issues with their paychecks. Additionally, they inform employees of any changes to the payment procedure as well as their pay and benefits.
They are also the ones who produce payslips.
* Payroll Management
    * Generate Payslip - You can generate payslip by clicking payslips
    * Generate Monthly Payroll Report
# IT Administrator
IT administrator responsibility is to assign permissions to users based on their role within an organization.
* Role-based access control
    * create user access level
    * update user access

# Codebase Structure

```md
📂 main
│   ├───📂 java
│   │   └───📂 com
│   │       └───📂 example
│   │           └───📂 payrollsystem
│   │               ├───📂 controller
│   │               │   ├───📂 employee // Contains controllers for managing employee-related operations
│   │               │   ├───📂 hr       // Contains controllers for HR-related operations
│   │               │   ├───📂 it       // Contains controllers for IT-related operations
│   │               │   └───📂 payroll  // Contains controllers for payroll-related operations
│   │               ├───📂 csv         // Contains classes for CSV file handling, also serve as database
│   │               ├───📂 model       // Contains domain model classes (ex. Employee, Timesheet, LeaveRequest,etc..)
│   │               ├───📂 path        // Contains classes related to file paths
│   │               ├───📂 repository  // Contains repository classes for CRUD operation
│   │               ├───📂 services    // Contains service classes for business logic
│   │               └───📂 util        // Contains utility classes
│   └───📂 resources
│       ├───📂 com
│       │   └───📂 example
│       │       └───📂 payrollsystem
│       │           ├───📂 csv         // Contains resource files related to CSV handling
│       │           ├───📂 employee    // Contains resource files related to employee views
│       │           ├───📂 hr          // Contains resource files related to HR views
│       │           │   └───📂 employee_crud // Contains resource files related to employee CRUD operations
│       │           └───📂 payroll     // Contains resource files related to payroll views
│       ├───📂 img                     // Contains image resources
│       │   └───📂 employee_profile_img // Contains profile images of employees
│       └───🖼️ motorcycle_icon.png    // Sample image resource
└───📂 test
    └───📂 java
        ├───📂 employee      // Contains test classes for employee module
        ├───📂 leaverequest // Contains test classes for leave request module
        ├───📂 payslip      // Contains test classes for payslip module
        └───📂 timesheet    // Contains test classes for timesheet module
```

Icons representation:

- 📂 indicates a directory/folder.
- 📜 indicates a file.
- 🖼️ indicates an image file.


# System Docs

[Payroll System Prep Document ](https://docs.google.com/spreadsheets/d/1spe_Lx8AG31F95FEtHJpxPaxt9Ax6iKzAuRsmkatw0s/edit?usp=sharing)

[Use case diagram](https://github.com/jomariabejo/payroII_system/blob/a1d611d9e6cb834c038a7d0863e76380b4abc1a8/use_case.drawio.png)

[Class diagram](https://lucid.app/documents/view/d49f161d-80ea-466a-94fc-75f765833882)

[Test Case Document](https://docs.google.com/spreadsheets/d/1mqaXos1OQitSR3YQzw1B401zxQNAwkHWs_cgjNFceTo/edit?usp=sharing)


# Group #3 A2101

* **Francis John Alintano**
* **Jomari Abejo**
* **Lance Francois Dominique Alvarez**

# Acknowledgement
- Armando Sta. Cruz III
- Mapúa Malayan Digital College


## License
[MIT](https://choosealicense.com/licenses/mit/)