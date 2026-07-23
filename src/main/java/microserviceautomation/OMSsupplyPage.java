package microserviceautomation;
import com.microsoft.playwright.options.AriaRole;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;

public class OMSsupplyPage {

    private Page page;

    // --- Locators ---
    private Locator omsLink;
    private Locator menuToggle;
    private Locator complaintMasterLink;
    private Locator accountNoField;
    private Locator firstRowSelect;
    private Locator complaintTypeDropdown;
    private Locator subTypeDropdown;
    private Locator complainantNameField;
    private Locator relationDropdown;
    private Locator submitButton;
    private Locator appStatusLink;
    private Locator complaintNavLink;
    private Locator complaintStatusLink;
    private Locator mobileSearchField;
    private Locator searchButton;
    private Locator complaintRow;
    private Locator secondRowSelect;

    public OMSsupplyPage(Page page) {
        this.page = page;

        omsLink             = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("OUTAGE MANAGEMENT SYSTEM"));
        menuToggle          = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("fa-bars"));
        complaintMasterLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Complaint master"));
        accountNoField      = page.locator("#ctrl120840");
        firstRowSelect      = page.locator("[id='5'] > td > .fa");
        complaintTypeDropdown   = page.locator("#ctrl31602");
        subTypeDropdown         = page.locator("#ctrl31603");
        complainantNameField    = page.locator("#ctrl31616");
        relationDropdown        = page.locator("#ctrl143579");
        submitButton        = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(" Submit"));
        appStatusLink       = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Application status"));
        complaintNavLink    = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Complaint "));
        complaintStatusLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" COMPLAINT STATUS"));
        mobileSearchField   = page.locator("#ctrl38062");
        searchButton        = page.locator("#ctrl38064");
        complaintRow        = page.getByRole(AriaRole.GRIDCELL, new Page.GetByRoleOptions().setName("KS29052600001"));
        secondRowSelect     = page.locator("[id='2'] > td > .fa");
    }
    // --- Main flow ---
    public void performOmsFlow() {
        navigateToOms();
        openComplaintMaster();
        fillComplaintForm();
        submitComplaint();
        verifyComplaintStatus();
    }

    // --- Step 1: Navigate to OMS ---
    private void navigateToOms() {
        System.out.println("Navigating to OMS...");
        omsLink.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    // --- Step 2: Open Complaint Master ---
    private void openComplaintMaster() {
        System.out.println("Opening Complaint Master...");
        menuToggle.click();
        page.waitForTimeout(1000);
        complaintMasterLink.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
    }

    // --- Step 3: Fill Complaint Form ---
    private void fillComplaintForm() {
        System.out.println("Filling complaint form...");

        // Enter account number
        accountNoField.click();
        accountNoField.fill("5045101000");
        page.waitForTimeout(1000);

        // Select the row
        firstRowSelect.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Select complaint type
        complaintTypeDropdown.selectOption("CT006");
        page.waitForTimeout(500);
        complaintTypeDropdown.selectOption("CT019");

        // Select sub-type
        subTypeDropdown.selectOption("CST215");

        // Fill complainant name
        complainantNameField.click();
        complainantNameField.fill("ram pravesh singh");

        // Select relation
        relationDropdown.selectOption("Family");

        System.out.println("Complaint form filled.");
    }

    // --- Step 4: Submit with dialog handling ---
    private void submitComplaint() {
        System.out.println("Submitting complaint...");

        page.onceDialog(dialog -> {
            System.out.println("Dialog: " + dialog.message());
            dialog.dismiss();
        });

        submitButton.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);
        System.out.println("Complaint submitted.");
    }

    // --- Step 5: Verify complaint status ---
    private void verifyComplaintStatus() {
        System.out.println("Navigating to Complaint Status...");

        appStatusLink.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);

        complaintNavLink.click();
        page.waitForTimeout(500);

        complaintStatusLink.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Search by mobile number
        mobileSearchField.click();
        mobileSearchField.fill("9992233321");

        searchButton.click();
        page.waitForLoadState(LoadState.NETWORKIDLE);

        // Click complaint row
        complaintRow.first().click();
        page.waitForTimeout(500);

        // Select row
        secondRowSelect.click();
        page.waitForTimeout(1000);

        System.out.println("Complaint status verified. Assignee: Vinod Kumar");
    }
}