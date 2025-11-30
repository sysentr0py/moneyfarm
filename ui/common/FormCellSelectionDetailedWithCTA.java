package com.moneyfarm.ui.common;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ui.SelectionBaseView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: FormCellSelectionDetailedWithCTA.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tH\u0016¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ui/common/FormCellSelectionDetailedWithCTA;", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getType", "Lcom/moneyfarm/ui/common/CellSelectionType;", "getCTAText", "", "getCTAIcon", "", "onCTAClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public interface FormCellSelectionDetailedWithCTA extends FormCellSelectionDetailed {
    default int getCTAIcon() {
        return 0;
    }

    default CharSequence getCTAText() {
        return null;
    }

    default Function0<Unit> onCTAClick() {
        return null;
    }

    /* compiled from: FormCellSelectionDetailedWithCTA.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DefaultImpls {
        @Deprecated
        public static boolean checked(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getAccepted();
        }

        @Deprecated
        public static boolean enabled(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.enabled();
        }

        @Deprecated
        public static CharSequence getBadge(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getBadge();
        }

        @Deprecated
        public static CharSequence getFooter(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getFooter();
        }

        @Deprecated
        public static CharSequence getHeader(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getHeader();
        }

        @Deprecated
        public static int getIcon(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getIcon();
        }

        @Deprecated
        public static SelectionBaseView.Style getSelectionViewStyle(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getSelectionViewStyle();
        }

        @Deprecated
        public static CharSequence getText(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getText();
        }

        @Deprecated
        public static Function0<Unit> onClick(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.onClick();
        }

        @Deprecated
        public static CharSequence[] searchIn(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.searchIn();
        }

        @Deprecated
        public static boolean showCheckbox(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.showCheckbox();
        }

        @Deprecated
        public static boolean showChevronDown(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.showChevronDown();
        }

        @Deprecated
        public static boolean showChevronRight(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.showChevronRight();
        }

        @Deprecated
        public static boolean showRadioButton(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.showRadioButton();
        }

        @Deprecated
        public static IconInterface stateIcon(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.stateIcon();
        }

        @Deprecated
        public static CellSelectionType getType(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.mo20870getType();
        }

        @Deprecated
        public static CharSequence getCTAText(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getCTAText();
        }

        @Deprecated
        public static int getCTAIcon(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.getCTAIcon();
        }

        @Deprecated
        public static Function0<Unit> onCTAClick(FormCellSelectionDetailedWithCTA formCellSelectionDetailedWithCTA) {
            return FormCellSelectionDetailedWithCTA.super.onCTAClick();
        }
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    default CellSelectionType mo20870getType() {
        return CellSelectionType.DetailedWithCTA;
    }
}
