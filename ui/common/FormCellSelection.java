package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;

/* compiled from: FormCellSelection.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\r\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0015\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007H\u0016¢\u0006\u0002\u0010\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/FormCellSelection;", "", "getType", "Lcom/moneyfarm/ui/common/CellSelectionType;", "getIcon", "", "searchIn", "", "", "()[Ljava/lang/CharSequence;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface FormCellSelection {
    default int getIcon() {
        return 0;
    }

    /* renamed from: getType */
    CellSelectionType mo20870getType();

    default CharSequence[] searchIn() {
        return new CharSequence[0];
    }

    /* compiled from: FormCellSelection.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static int getIcon(FormCellSelection formCellSelection) {
            return FormCellSelection.super.getIcon();
        }

        @Deprecated
        public static CharSequence[] searchIn(FormCellSelection formCellSelection) {
            return FormCellSelection.super.searchIn();
        }
    }
}
