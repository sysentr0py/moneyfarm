package com.moneyfarm.sections.account.documents;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.account.documents.DocumentsActivity;
import com.moneyfarm.sections.account.documents.DocumentsUIModel;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: DocumentsActivity.kt */
@Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¨\u0006\u000b"}, d2 = {"com/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getHeader", "", "getText", "getFooter", "showChevronRight", "", "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1 implements FormCellSelectionDetailed {
    final /* synthetic */ DocumentsUIModel.Document $item;
    final /* synthetic */ DocumentsActivity.DocumentsFragment.ViewHolderDocument this$0;

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1(DocumentsUIModel.Document document, DocumentsActivity.DocumentsFragment.ViewHolderDocument viewHolderDocument) {
        this.$item = document;
        this.this$0 = viewHolderDocument;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean enabled() {
        return super.enabled();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getBadge() {
        return super.getBadge();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public int getIcon() {
        return super.getIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public SelectionBaseView.Style getSelectionViewStyle() {
        return super.getSelectionViewStyle();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    public CellSelectionType mo20870getType() {
        return super.mo20870getType();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public Function0<Unit> onClick() {
        final DocumentsActivity.DocumentsFragment.ViewHolderDocument viewHolderDocument = this.this$0;
        final DocumentsUIModel.Document document = this.$item;
        return new Function0() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1.onClick$lambda$0(DocumentsActivity.DocumentsFragment.ViewHolderDocument.this, document);
                return onClick$lambda$0;
            }
        };
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        return super.searchIn();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showCheckbox() {
        return super.showCheckbox();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronDown() {
        return super.showChevronDown();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showRadioButton() {
        return super.showRadioButton();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public IconInterface stateIcon() {
        return super.stateIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getHeader() {
        return this.$item.getName();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getText() {
        return this.$item.getPeriod();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getFooter() {
        return MfStringUtils.INSTANCE.formatDateLong(this.$item.getDate());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(DocumentsActivity.DocumentsFragment.ViewHolderDocument viewHolderDocument, DocumentsUIModel.Document document) {
        viewHolderDocument.getGetDocumentFile().invoke(document);
        return Unit.INSTANCE;
    }
}
