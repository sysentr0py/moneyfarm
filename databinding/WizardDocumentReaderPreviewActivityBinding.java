package com.moneyfarm.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.moneyfarm.R;
import com.pdfview.PDFView;

/* loaded from: classes9.dex */
public final class WizardDocumentReaderPreviewActivityBinding implements ViewBinding {
    public final PDFView documentReaderPDFView;
    private final LinearLayout rootView;

    private WizardDocumentReaderPreviewActivityBinding(LinearLayout linearLayout, PDFView pDFView) {
        this.rootView = linearLayout;
        this.documentReaderPDFView = pDFView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static WizardDocumentReaderPreviewActivityBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static WizardDocumentReaderPreviewActivityBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View inflate = layoutInflater.inflate(R.layout.wizard_document_reader_preview_activity, viewGroup, false);
        if (z) {
            viewGroup.addView(inflate);
        }
        return bind(inflate);
    }

    public static WizardDocumentReaderPreviewActivityBinding bind(View view) {
        int i = R.id.documentReaderPDFView;
        PDFView pDFView = (PDFView) ViewBindings.findChildViewById(view, i);
        if (pDFView != null) {
            return new WizardDocumentReaderPreviewActivityBinding((LinearLayout) view, pDFView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
