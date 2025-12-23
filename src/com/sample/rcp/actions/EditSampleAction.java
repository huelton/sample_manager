package com.sample.rcp.actions;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.PlatformUI;

import com.sample.rcp.dialogs.SampleDialog;
import com.sample.rcp.model.Sample;
import com.sample.rcp.service.SampleService;
import com.sample.rcp.views.SampleView;

/**
 * Action to edit an existing sample record.
 */
public class EditSampleAction extends Action {
    
    public EditSampleAction() {
        super("Editar Amostra");
        setId("com.sample.rcp.actions.EditSampleAction");
        setToolTipText("Modificar o registro selecionado");
    }
    
    @Override
    public void run() {
        IWorkbenchWindow window = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
        if (window == null) {
            return;
        }
        
        SampleView view = getView();
        if (view == null) {
            return;
        }
        
        Sample selected = view.getSelectedSample();
        if (selected == null) {
            MessageDialog.openInformation(window.getShell(), "Nenhuma Seleção", 
                "Selecione uma amostra para editar.");
            return;
        }
        
        Sample copy = createCopy(selected);
        
        SampleDialog dialog = new SampleDialog(window.getShell(), copy);
        if (dialog.open() == Dialog.OK) {
            Sample updated = dialog.getSample();
            SampleService.getInstance().updateSample(updated);
            view.refresh();
        }
    }
    
    private Sample createCopy(Sample original) {
        Sample copy = new Sample();
        copy.setId(original.getId());
        copy.setName(original.getName());
        copy.setDate(original.getDate());
        copy.setDescription(original.getDescription());
        return copy;
    }
    
    private SampleView getView() {
        IWorkbenchWindow window = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
        if (window != null && window.getActivePage() != null) {
            return (SampleView) window.getActivePage().findView(SampleView.ID);
        }
        return null;
    }
}

