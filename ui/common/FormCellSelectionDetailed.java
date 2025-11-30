package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.SelectionBaseView;
import com.rudderstack.android.sdk.core.ReportManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FormCellSelectionDetailed.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\fH\u0016J\b\u0010\u000e\u001a\u00020\fH\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\fH\u0016J\b\u0010\u0013\u001a\u00020\fH\u0016J\u0010\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¨\u0006\u0017À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "Lcom/moneyfarm/ui/common/FormCellSelection;", "getType", "Lcom/moneyfarm/ui/common/CellSelectionType;", "getBadge", "", "getHeader", "getText", "getFooter", "getSelectionViewStyle", "Lcom/moneyfarm/ui/SelectionBaseView$Style;", "showChevronRight", "", "showChevronDown", "showCheckbox", "showRadioButton", "stateIcon", "Lcom/moneyfarm/ds/IconInterface;", "checked", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface FormCellSelectionDetailed extends FormCellSelection {
    /* renamed from: checked */
    default boolean getAccepted() {
        return false;
    }

    default boolean enabled() {
        return true;
    }

    default CharSequence getBadge() {
        return null;
    }

    default CharSequence getFooter() {
        return null;
    }

    default CharSequence getHeader() {
        return null;
    }

    default CharSequence getText() {
        return null;
    }

    default Function0<Unit> onClick() {
        return null;
    }

    default boolean showCheckbox() {
        return false;
    }

    default boolean showChevronDown() {
        return false;
    }

    default boolean showChevronRight() {
        return false;
    }

    default boolean showRadioButton() {
        return false;
    }

    default IconInterface stateIcon() {
        return null;
    }

    /* compiled from: FormCellSelectionDetailed.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static int getIcon(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getIcon();
        }

        @Deprecated
        public static CharSequence[] searchIn(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.searchIn();
        }

        @Deprecated
        public static CellSelectionType getType(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.mo20870getType();
        }

        @Deprecated
        public static CharSequence getBadge(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getBadge();
        }

        @Deprecated
        public static CharSequence getHeader(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getHeader();
        }

        @Deprecated
        public static CharSequence getText(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getText();
        }

        @Deprecated
        public static CharSequence getFooter(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getFooter();
        }

        @Deprecated
        public static SelectionBaseView.Style getSelectionViewStyle(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getSelectionViewStyle();
        }

        @Deprecated
        public static boolean showChevronRight(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.showChevronRight();
        }

        @Deprecated
        public static boolean showChevronDown(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.showChevronDown();
        }

        @Deprecated
        public static boolean showCheckbox(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.showCheckbox();
        }

        @Deprecated
        public static boolean showRadioButton(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.showRadioButton();
        }

        @Deprecated
        public static IconInterface stateIcon(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.stateIcon();
        }

        @Deprecated
        public static boolean checked(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.getAccepted();
        }

        @Deprecated
        public static boolean enabled(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.enabled();
        }

        @Deprecated
        public static Function0<Unit> onClick(FormCellSelectionDetailed formCellSelectionDetailed) {
            return FormCellSelectionDetailed.super.onClick();
        }
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    default CellSelectionType mo20870getType() {
        return CellSelectionType.Detailed;
    }

    default SelectionBaseView.Style getSelectionViewStyle() {
        return SelectionBaseView.Style.Default;
    }
}
