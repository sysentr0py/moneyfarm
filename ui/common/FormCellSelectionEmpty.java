package com.moneyfarm.ui.common;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: FormCellSelectionEmpty.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/FormCellSelectionEmpty;", "Lcom/moneyfarm/ui/common/FormCellSelection;", "getType", "Lcom/moneyfarm/ui/common/CellSelectionType;", "getContent", "Landroid/view/View;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface FormCellSelectionEmpty extends FormCellSelection {
    View getContent();

    /* compiled from: FormCellSelectionEmpty.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static int getIcon(FormCellSelectionEmpty formCellSelectionEmpty) {
            return FormCellSelectionEmpty.super.getIcon();
        }

        @Deprecated
        public static CharSequence[] searchIn(FormCellSelectionEmpty formCellSelectionEmpty) {
            return FormCellSelectionEmpty.super.searchIn();
        }

        @Deprecated
        public static CellSelectionType getType(FormCellSelectionEmpty formCellSelectionEmpty) {
            return FormCellSelectionEmpty.super.mo20870getType();
        }
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    default CellSelectionType mo20870getType() {
        return CellSelectionType.Empty;
    }
}
