package com.sample.rcp.actions;

import org.eclipse.jface.action.Action;
import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.ui.IWorkbenchWindow;
import org.eclipse.ui.PlatformUI;

import com.sample.rcp.model.Sample;
import com.sample.rcp.service.SampleService;
import com.sample.rcp.views.SampleView;

/**
 * Action to remove a sample record.
 */
public class DeleteSampleAction extends Action {
    
    public DeleteSampleAction() {
        super("Delete Sample");
        setId("com.sample.rcp.actions.DeleteSampleAction");
        setToolTipText("Remove the selected record");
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
            MessageDialog.openInformation(window.getShell(), "No Selection", 
                "Select a sample to delete.");
            return;
        }
        
        String name = selected.getName();
        String message = "Do you really want to delete the sample '" + name + "'?";
        boolean confirm = MessageDialog.openQuestion(window.getShell(), 
            "Confirm Deletion", message);
        
        if (confirm) {
            SampleService.getInstance().deleteSample(selected.getId());
            view.refresh();
        }
    }
    
    private SampleView getView() {
        IWorkbenchWindow window = PlatformUI.getWorkbench().getActiveWorkbenchWindow();
        if (window != null && window.getActivePage() != null) {
            return (SampleView) window.getActivePage().findView(SampleView.ID);
        }
        return null;
    }
}

