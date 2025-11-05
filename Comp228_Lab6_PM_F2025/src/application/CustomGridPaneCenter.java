package application;

import com.pm.lab6.ApplicationForm;
import com.pm.lab6.ReadHandlerClass;
import com.pm.lab6.SubmitHandlerClass;

import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputControl;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

class CustomGridPaneCenter extends GridPane {

    private TextField txtFirstName = new TextField();
    private TextField txtLastName = new TextField();
    private TextField txtEmail = new TextField();
    private TextField txtPersonalWebsite = new TextField("http://");
    private TextField txtPosition = new TextField();
    private TextField txtSalary = new TextField();
    private TextField txtStart = new TextField();
    private TextField txtPhone = new TextField();
    private TextField txtFax = new TextField();
    private RadioButton rbYes = new RadioButton("Yes");
    private RadioButton rbNo = new RadioButton("No");
    private RadioButton rbNotSure = new RadioButton("Not sure");
    private TextField txtPreviousCompany = new TextField();
    private TextArea txtComments = new TextArea();

    public CustomGridPaneCenter() {

        setAlignment(Pos.CENTER);

        setHgap(10);
        setVgap(10);
        setPadding(new Insets(10));

        // Create two columns with equal width
        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);

        getColumnConstraints().addAll(col1, col2);

        // Create Application Title
        Text title = new Text("Job Application Form");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        add(title, 0, 0, 2, 1);
        GridPane.setColumnSpan(title, 2);
        GridPane.setHalignment(title, HPos.CENTER);

        // Get First Name
        Label lblFirstName = new Label("First name *");
        add(lblFirstName, 0, 1);
        add(txtFirstName, 0, 2);

        // Get Last Name
        Label lblLastName = new Label("Last name *");
        add(lblLastName, 1, 1);
        add(txtLastName, 1, 2);

        // Get Email
        Label lblEmail = new Label("Email *");
        add(lblEmail, 0, 3, 2, 1);
        add(txtEmail, 0, 4, 2, 1);

        // Get Personal Website URL
        Label lblPersonalWebsite = new Label("Personal website");
        add(lblPersonalWebsite, 0, 5, 2, 1);
        add(txtPersonalWebsite, 0, 6, 2, 1);

        // Get Applied Position
        Label lblPosition = new Label("Position you are applying for *");
        add(lblPosition, 0, 7, 2, 1);
        add(txtPosition, 0, 8, 2, 1);

        // Get Salary Requirements
        Label lblSalary = new Label("Salary requirements");
        add(lblSalary, 0, 9);
        add(txtSalary, 0, 10);

        // Get Start Date
        Label lblStart = new Label("When can you start?");
        add(lblStart, 1, 9);
        add(txtStart, 1, 10);

        // Get Phone Number
        Label lblPhone = new Label("Phone *");
        add(lblPhone, 0, 11);
        add(txtPhone, 0, 12);

        // Get Fax Number
        Label lblFax = new Label("Fax");
        add(lblFax, 1, 11);
        add(txtFax, 1, 12);

        // Get Relocation Status
        Label lblRelocate = new Label("Are you willing to relocate?");
        add(lblRelocate, 0, 13, 2, 1);
        ToggleGroup tgRelocate = new ToggleGroup();
        rbYes.setToggleGroup(tgRelocate);
        rbNo.setToggleGroup(tgRelocate);
        rbNotSure.setToggleGroup(tgRelocate);

        HBox hbRelocate = new HBox(10, rbYes, rbNo, rbNotSure);
        add(hbRelocate, 0, 14, 2, 1);

        // Get Name of Previous Company
        Label lblPreviousCompany = new Label("Last company you worked for");
        add(lblPreviousCompany, 0, 15, 2, 1);
        add(txtPreviousCompany, 0, 16, 2, 1);

        // Get Reference / Comments / Questions
        Label lblComments = new Label("Reference / Comments / Questions");
        add(lblComments, 0, 17, 2, 1);
        txtComments.setWrapText(true);
        txtComments.setPrefHeight(120);
        add(txtComments, 0, 18, 2, 1);

        // Create Submit Button
        Button bySubmit = new Button("Send Application");
        bySubmit.setStyle((bySubmit.getStyle() == null ? "" : bySubmit.getStyle())
            + "-fx-background-color: green; -fx-text-fill: white; -fx-cursor: hand;");

        // Create Read Button
        Button byRead = new Button("Read Application");
        byRead.setStyle((byRead.getStyle() == null ? "" : byRead.getStyle())
            + "-fx-background-color: green; -fx-text-fill: white; -fx-cursor: hand;");

        // HBox for Buttons
        HBox hbButtons = new HBox(10, bySubmit, byRead);
        hbButtons.setAlignment(Pos.CENTER);
        add(hbButtons, 0, 20, 2, 1);
        GridPane.setHalignment(hbButtons, HPos.CENTER);

        // Set Submit Button Actions
        bySubmit.setOnAction(e -> {
            if (!ValidateData()) return;

            ApplicationForm applicationForm = CreateApplicationForm();
            if (applicationForm == null) return;

            SubmitHandlerClass hdlSubmit = new SubmitHandlerClass(applicationForm);
            hdlSubmit.handle(e);
        });

        // Set Read Button Actions
        ReadHandlerClass hdlRead = new ReadHandlerClass();
        byRead.setOnAction(e -> {
            hdlRead.handle(e);

            ApplicationForm applicationForm = hdlRead.GetApplicationForm();
            if (applicationForm == null) return;

            EnterFormFields(applicationForm);
        });

        // Create Clear Button
        Button byClear = new Button("Clear");
        add(byClear, 1, 20);
        byClear.setStyle((byClear.getStyle() == null ? "" : byClear.getStyle())
            + "-fx-cursor: hand;");
        GridPane.setHalignment(byClear, HPos.RIGHT);
        byClear.setOnAction(e -> ClearFormFields());
    }

    private void ClearFormFields() {
        txtFirstName.clear();
        txtLastName.clear();
        txtEmail.clear();
        txtPersonalWebsite.setText("http://");
        txtPosition.clear();
        txtSalary.clear();
        txtStart.clear();
        txtPhone.clear();
        txtFax.clear();
        rbYes.setSelected(false);
        rbNo.setSelected(false);
        rbNotSure.setSelected(false);
        txtPreviousCompany.clear();
        txtComments.clear();
        txtFirstName.requestFocus();
    }

    private void EnterFormFields(ApplicationForm application) {
        txtFirstName.setText(application.getFirstName());
        txtLastName.setText(application.getLastName());
        txtEmail.setText(application.getEmail());
        txtPersonalWebsite.setText(application.getWebsite());
        txtPosition.setText(application.getPosition());
        txtSalary.setText(application.getSalary());
        txtStart.setText(application.getStartDate());
        txtPhone.setText(application.getPhone());
        txtFax.setText(application.getFax());

        String relocate = application.getRelocate();
        if (relocate.equals("Yes")) rbYes.setSelected(true);
        else if (relocate.equals("No")) rbNo.setSelected(true);
        else rbNotSure.setSelected(true);

        txtPreviousCompany.setText(application.getPreviousCompany());
        txtComments.setText(application.getComments());
    }

    private ApplicationForm CreateApplicationForm() {
        // Determine selected relocate radio button
        String relocateAnswer = rbYes.isSelected() ? "Yes"
            : rbNo.isSelected() ? "No"
            : "Not sure";

        // Create the object with values from the form
        ApplicationForm application = new ApplicationForm();
        application.setFirstName(txtFirstName.getText().trim());
        application.setLastName(txtLastName.getText().trim());
        application.setEmail(txtEmail.getText().trim());
        application.setWebsite(txtPersonalWebsite.getText().trim());
        application.setPosition(txtPosition.getText().trim());
        application.setSalary(txtSalary.getText().trim());
        application.setStartDate(txtStart.getText().trim());
        application.setPhone(txtPhone.getText().trim());
        application.setFax(txtFax.getText().trim());
        application.setRelocate(relocateAnswer);
        application.setPreviousCompany(txtPreviousCompany.getText().trim());
        application.setComments(txtComments.getText().trim());

        return application;
    }

    private boolean ValidateData() {
        
        // Validate required fields
        StringBuilder missing = new StringBuilder();
        boolean valid = true;

        TextInputControl[] allTxt = new TextInputControl[] { txtFirstName, txtLastName, txtEmail, txtPosition, txtPhone };

        for (TextInputControl txt : allTxt) 
        {
            if (txt.getText() == null || txt.getText().trim().isEmpty()) {
                String labelText = ((Label) getChildren().get(getChildren().indexOf(txt) - 1)).getText();
                labelText = labelText.substring(0, labelText.length() - 2); // remove trailing " *"
                
                missing.append("- ").append(labelText).append("\n");
                if (valid) {
                    txt.requestFocus();
                    valid = false;
                }
            }
        }

        if (missing.length() > 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Missing Required Fields");
            alert.setHeaderText("Please complete the required fields");
            alert.setContentText("The following fields are required:\n" + missing.toString());
            alert.showAndWait();

            return false;
        }

        // Basic email format check
        String email = txtEmail.getText().trim();
        if (!email.matches("^.+@.+\\..+$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Email");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid email address.");
            alert.showAndWait();

            return false;
        }

        // Basic phone format check (digits, spaces, +, -, parentheses)
        String phone = txtPhone.getText().trim();
        if (!phone.matches("^[0-9\\s+\\-()]+$")) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Phone");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid phone number (digits, spaces, +, -, parentheses).");
            alert.showAndWait();

            return false;
        }

        return true;
    }

}
