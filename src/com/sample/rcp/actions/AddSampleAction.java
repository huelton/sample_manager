package com.sample.rcp.actions;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.dialogs.Dialog;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.PlatformUI;

import com.sample.rcp.dialogs.SampleDialog;
import com.sample.rcp.model.Sample;
import com.sample.rcp.service.SampleService;
import com.sample.rcp.views.SampleView;

/**
 * Action to add a new sample record.
 */
public class AddSampleAction extends Action {
    
    public AddSampleAction() {
        super("Adicionar Amostra");
        setId("com.sample.rcp.actions.AddSampleAction");
        setToolTipText("Criar um novo registro de amostra");
    }
    
    @Override
    public void run() {
        IWorkbenchWindow window = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
        if (window == null) {
            return;
        }
        
        SampleDialog dialog = new SampleDialog(window.getShell(), null);
        int result = dialog.open();
        
        if (result == Dialog.OK) {
            Sample newSample = dialog.getSample();
            SampleService.getInstance().addSample(newSample);
            refreshView();
        }
    }
    
    private void refreshView() {
        IWorkbenchWindow window = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
        if (window == null || window.getActivePage() == null) {
            return;
        }
        
        SampleView view = (SampleView) window.getActivePage().findView(SampleView.ID);
        if (view != null) {
            view.refresh();
        }
    }
}

