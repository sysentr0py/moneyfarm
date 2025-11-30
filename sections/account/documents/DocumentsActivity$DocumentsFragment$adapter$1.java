package com.moneyfarm.sections.account.documents;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.account.documents.DocumentsActivity;
import com.moneyfarm.sections.account.documents.DocumentsUIModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DocumentsActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class DocumentsActivity$DocumentsFragment$adapter$1 extends FunctionReferenceImpl implements Function1<DocumentsUIModel.Document, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentsActivity$DocumentsFragment$adapter$1(Object obj) {
        super(1, obj, DocumentsActivity.DocumentsFragment.class, "getDocumentFile", "getDocumentFile(Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Document;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(DocumentsUIModel.Document document) {
        invoke2(document);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(DocumentsUIModel.Document document) {
        ((DocumentsActivity.DocumentsFragment) this.receiver).getDocumentFile(document);
    }
}
