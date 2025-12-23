package com.sample.rcp.views;

import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.ColumnLabelProvider;
import org.eclipse.jface.viewers.IStructuredSelection;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.jface.viewers.TableViewerColumn;
import org.eclipse.swt.SWT;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.Table;
import org.eclipse.ui.part.ViewPart;

import com.sample.rcp.model.Sample;
import com.sample.rcp.service.SampleService;

import java.time.format.DateTimeFormatter;

/**
 * Main view that displays the table with all sample records.
 */
public class SampleView extends ViewPart {
    public static final String ID = "com.sample.rcp.views.SampleView";
    
    private TableViewer table;
    private SampleService service;
    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    @Override
    public void createPartControl(Composite parent) {
        service = SampleService.getInstance();
        
        GridLayout layout = new GridLayout(1, false);
        parent.setLayout(layout);
        
        int tableStyle = SWT.MULTI | SWT.H_SCROLL | SWT.V_SCROLL | SWT.FULL_SELECTION | SWT.BORDER;
        table = new TableViewer(parent, tableStyle);
        
        Table tableWidget = table.getTable();
        GridData tableData = new GridData(SWT.FILL, SWT.FILL, true, true);
        tableWidget.setLayoutData(tableData);
        tableWidget.setHeaderVisible(true);
        tableWidget.setLinesVisible(true);
        
        setupTableColumns();
        
        table.setContentProvider(new ArrayContentProvider());
        loadData();
        
        getSite().setSelectionProvider(table);
    }
    
    private void setupTableColumns() {
        // Name column
        TableViewerColumn nameColumn = new TableViewerColumn(table, SWT.NONE);
        nameColumn.getColumn().setWidth(200);
        nameColumn.getColumn().setText("Nome da Amostra");
        nameColumn.setLabelProvider(new ColumnLabelProvider() {
            @Override
            public String getText(Object element) {
                Sample s = (Sample) element;
                return s.getName() != null ? s.getName() : "";
            }
        });
        
        // Date column
        TableViewerColumn dateColumn = new TableViewerColumn(table, SWT.NONE);
        dateColumn.getColumn().setWidth(150);
        dateColumn.getColumn().setText("Data");
        dateColumn.setLabelProvider(new ColumnLabelProvider() {
            @Override
            public String getText(Object element) {
                Sample s = (Sample) element;
                if (s.getDate() == null) {
                    return "";
                }
                return s.getDate().format(DATE_FORMAT);
            }
        });
        
        // Description column
        TableViewerColumn descColumn = new TableViewerColumn(table, SWT.NONE);
        descColumn.getColumn().setWidth(300);
        descColumn.getColumn().setText("Descrição");
        descColumn.setLabelProvider(new ColumnLabelProvider() {
            @Override
            public String getText(Object element) {
                Sample s = (Sample) element;
                return s.getDescription() != null ? s.getDescription() : "";
            }
        });
    }
    
    private void loadData() {
        table.setInput(service.getAllSamples());
    }
    
    public void refresh() {
        loadData();
        table.refresh();
    }
    
    public Sample getSelectedSample() {
        IStructuredSelection selection = (IStructuredSelection) table.getSelection();
        Object firstElement = selection.getFirstElement();
        if (firstElement instanceof Sample) {
            return (Sample) firstElement;
        }
        return null;
    }
    
    @Override
    public void setFocus() {
        table.getControl().setFocus();
    }
}

