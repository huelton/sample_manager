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
        super("Excluir Amostra");
        setId("com.sample.rcp.actions.DeleteSampleAction");
        setToolTipText("Remover o registro selecionado");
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
                "Selecione uma amostra para excluir.");
            return;
        }
        
        String name = selected.getName();
        String message = "Deseja realmente excluir a amostra '" + name + "'?";
        boolean confirm = MessageDialog.openQuestion(window.getShell(), 
            "Confirmar Exclusão", message);
        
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

