package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.text.TextStyle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: QuickActionButton.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0010\u0011B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058aX \u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058aX \u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058aX \u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\r8aX \u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/composables/QuickActionButtonStyle;", "", "<init>", "()V", "buttonBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "getButtonBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "buttonContentColor", "getButtonContentColor", "labelColor", "getLabelColor", "labelStyle", "Landroidx/compose/ui/text/TextStyle;", "getLabelStyle", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "Primary", "Secondary", "Lcom/moneyfarm/ds/composables/QuickActionButtonStyle$Primary;", "Lcom/moneyfarm/ds/composables/QuickActionButtonStyle$Secondary;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public abstract class QuickActionButtonStyle {
    public static final int $stable = 0;

    public /* synthetic */ QuickActionButtonStyle(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract long getButtonBackgroundColor(Composer composer, int i);

    public abstract long getButtonContentColor(Composer composer, int i);

    public abstract long getLabelColor(Composer composer, int i);

    public abstract TextStyle getLabelStyle(Composer composer, int i);

    private QuickActionButtonStyle() {
    }

    /* compiled from: QuickActionButton.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\r8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/composables/QuickActionButtonStyle$Primary;", "Lcom/moneyfarm/ds/composables/QuickActionButtonStyle;", "<init>", "()V", "buttonBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "getButtonBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "buttonContentColor", "getButtonContentColor", "labelColor", "getLabelColor", "labelStyle", "Landroidx/compose/ui/text/TextStyle;", "getLabelStyle", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Primary extends QuickActionButtonStyle {
        public static final int $stable = 0;
        public static final Primary INSTANCE = new Primary();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Primary)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1752931698;
        }

        public String toString() {
            return "Primary";
        }

        private Primary() {
            super(null);
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getButtonBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(847111425);
            ComposerKt.sourceInformation(composer, "C(<get-buttonBackgroundColor>)58@2246L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(847111425, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Primary.<get-buttonBackgroundColor> (QuickActionButton.kt:58)");
            }
            long m12391getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getToken().getPrimary().m12391getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12391getRegular0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getButtonContentColor(Composer composer, int i) {
            composer.startReplaceGroup(878984103);
            ComposerKt.sourceInformation(composer, "C(<get-buttonContentColor>)61@2377L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(878984103, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Primary.<get-buttonContentColor> (QuickActionButton.kt:61)");
            }
            long m12376getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getOnToken().getPrimary().m12376getStrong0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12376getStrong0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getLabelColor(Composer composer, int i) {
            composer.startReplaceGroup(5705671);
            ComposerKt.sourceInformation(composer, "C(<get-labelColor>)64@2501L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(5705671, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Primary.<get-labelColor> (QuickActionButton.kt:64)");
            }
            long m12665getPrimary0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12665getPrimary0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12665getPrimary0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public TextStyle getLabelStyle(Composer composer, int i) {
            composer.startReplaceGroup(247455622);
            ComposerKt.sourceInformation(composer, "C(<get-labelStyle>)67@2618L10:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(247455622, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Primary.<get-labelStyle> (QuickActionButton.kt:67)");
            }
            TextStyle label3 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getLabel3();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return label3;
        }
    }

    /* compiled from: QuickActionButton.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\r8QX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/composables/QuickActionButtonStyle$Secondary;", "Lcom/moneyfarm/ds/composables/QuickActionButtonStyle;", "<init>", "()V", "buttonBackgroundColor", "Landroidx/compose/ui/graphics/Color;", "getButtonBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "buttonContentColor", "getButtonContentColor", "labelColor", "getLabelColor", "labelStyle", "Landroidx/compose/ui/text/TextStyle;", "getLabelStyle", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Secondary extends QuickActionButtonStyle {
        public static final int $stable = 0;
        public static final Secondary INSTANCE = new Secondary();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Secondary)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1964827876;
        }

        public String toString() {
            return "Secondary";
        }

        private Secondary() {
            super(null);
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getButtonBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(1642077875);
            ComposerKt.sourceInformation(composer, "C(<get-buttonBackgroundColor>)73@2796L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1642077875, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Secondary.<get-buttonBackgroundColor> (QuickActionButton.kt:73)");
            }
            long m12646getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getTertiary().m12646getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12646getRegular0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getButtonContentColor(Composer composer, int i) {
            composer.startReplaceGroup(-2088016935);
            ComposerKt.sourceInformation(composer, "C(<get-buttonContentColor>)76@2921L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2088016935, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Secondary.<get-buttonContentColor> (QuickActionButton.kt:76)");
            }
            long m12359getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getAccent().getBase().getPrimary().m12359getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12359getRegular0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public long getLabelColor(Composer composer, int i) {
            composer.startReplaceGroup(504999929);
            ComposerKt.sourceInformation(composer, "C(<get-labelColor>)79@3043L6:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(504999929, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Secondary.<get-labelColor> (QuickActionButton.kt:79)");
            }
            long m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12666getRegular0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.QuickActionButtonStyle
        public TextStyle getLabelStyle(Composer composer, int i) {
            composer.startReplaceGroup(898468856);
            ComposerKt.sourceInformation(composer, "C(<get-labelStyle>)82@3160L10:QuickActionButton.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(898468856, i, -1, "com.moneyfarm.ds.composables.QuickActionButtonStyle.Secondary.<get-labelStyle> (QuickActionButton.kt:82)");
            }
            TextStyle footer1 = MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getFooter1();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return footer1;
        }
    }
}
