package com.sample.rcp.dialogs;

import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.jface.dialogs.IDialogConstants;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Control;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Shell;
import org.eclipse.swt.widgets.Text;

import com.sample.rcp.model.Sample;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Dialog for creating and editing sample records.
 */
public class SampleDialog extends Dialog {
    private Sample currentSample;
    private Text nameText;
    private Text dateText;
    private Text descriptionText;
    private final boolean editing;
    
    public SampleDialog(Shell parentShell, Sample sample) {
        super(parentShell);
        this.currentSample = sample != null ? sample : new Sample();
        this.editing = sample != null;
    }
    
    @Override
    protected void configureShell(Shell newShell) {
        super.configureShell(newShell);
        String title = editing ? "Editar Amostra" : "Nova Amostra";
        newShell.setText(title);
    }
    
    @Override
    protected Control createDialogArea(Composite parent) {
        Composite container = (Composite) super.createDialogArea(parent);
        GridLayout gridLayout = new GridLayout(2, false);
        gridLayout.marginRight = 5;
        gridLayout.marginLeft = 10;
        container.setLayout(gridLayout);
        
        createNameField(container);
        createDataField(container);
        createDescriptionField(container);
        
        return container;
    }
    
    private void createNameField(Composite container) {
        Label nameLabel = new Label(container, SWT.NONE);
        nameLabel.setText("Nome da Amostra:");
        
        nameText = new Text(container, SWT.BORDER);
        GridData nameData = new GridData(GridData.FILL_HORIZONTAL);
        nameText.setLayoutData(nameData);
        
        if (editing && currentSample.getName() != null) {
            nameText.setText(currentSample.getName());
        }
    }
    
    private void createDataField(Composite container) {
        Label dateLabel = new Label(container, SWT.NONE);
        dateLabel.setText("Data (yyyy-MM-dd):");
        
        dateText = new Text(container, SWT.BORDER);
        GridData dateGrid = new GridData(GridData.FILL_HORIZONTAL);
        dateText.setLayoutData(dateGrid);
        
        if (editing && currentSample.getDate() != null) {
            dateText.setText(currentSample.getDate().toString());
        } else {
            dateText.setText(LocalDate.now().toString());
        }
    }
    
    private void createDescriptionField(Composite container) {
        Label descLabel = new Label(container, SWT.NONE);
        descLabel.setText("Descrição:");
        
        int descStyle = SWT.BORDER | SWT.MULTI | SWT.WRAP | SWT.V_SCROLL;
        descriptionText = new Text(container, descStyle);
        GridData descGrid = new GridData(GridData.FILL_BOTH);
        descGrid.heightHint = 100;
        descriptionText.setLayoutData(descGrid);
        
        if (editing && currentSample.getDescription() != null) {
            descriptionText.setText(currentSample.getDescription());
        }
    }
    
    @Override
    protected void createButtonsForButtonBar(Composite parent) {
        createButton(parent, IDialogConstants.OK_ID, "OK", true);
        createButton(parent, IDialogConstants.CANCEL_ID, "Cancelar", false);
    }
    
    @Override
    protected void okPressed() {
        String name = nameText.getText().trim();
        String dateStr = dateText.getText().trim();
        String description = descriptionText.getText().trim();
        
        if (name.length() == 0) {
            MessageDialog.openError(getShell(), "Erro de Validação", 
                "O nome da amostra não pode estar vazio.");
            return;
        }
        
        LocalDate date;
        try {
            date = LocalDate.parse(dateStr);
        } catch (DateTimeParseException ex) {
            MessageDialog.openError(getShell(), "Erro de Validação", 
                "Formato de data inválido. Use o formato yyyy-MM-dd.");
            return;
        }
        
        currentSample.setName(name);
        currentSample.setDate(date);
        currentSample.setDescription(description);
        
        super.okPressed();
    }
    
    public Sample getSample() {
        return currentSample;
    }
}

