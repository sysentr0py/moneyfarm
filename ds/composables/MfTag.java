package com.moneyfarm.ds.composables;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.ContentColorKt;
import androidx.compose.material.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MfTag.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001aB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b0\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u0014H\u0007¢\u0006\u0002\u0010\u0015JT\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2 \b\u0002\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0011¢\u0006\u0002\b\u0013¢\u0006\u0002\b\u00142\u0011\u0010\u0017\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0018¢\u0006\u0002\b\u0013H\u0007¢\u0006\u0002\u0010\u0019R\u0015\u0010\u0004\u001a\u00020\u00058Â\u0002X\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\b\u001a\u00020\u00058Æ\u0002¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ds/composables/MfTag;", "", "<init>", "()V", "IconSize", "Landroidx/compose/ui/unit/Dp;", "getIconSize-D9Ej5fM", "()F", "VerticalPadding", "getVerticalPadding-D9Ej5fM", "IconOnly", "", "style", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "modifier", "Landroidx/compose/ui/Modifier;", "icon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/BoxScope;", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "(Lcom/moneyfarm/ds/composables/MfTag$Style;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/Composer;II)V", "WithText", "text", "Lkotlin/Function0;", "(Lcom/moneyfarm/ds/composables/MfTag$Style;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;II)V", "Style", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class MfTag {
    public static final int $stable = 0;
    public static final MfTag INSTANCE = new MfTag();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconOnly$lambda$2(MfTag mfTag, Style style, Modifier modifier, Function3 function3, int i, int i2, Composer composer, int i3) {
        mfTag.IconOnly(style, modifier, function3, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WithText$lambda$6(MfTag mfTag, Style style, Modifier modifier, Function3 function3, Function2 function2, int i, int i2, Composer composer, int i3) {
        mfTag.WithText(style, modifier, function3, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private MfTag() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: MfTag.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u000f8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/composables/MfTag$Style;", "", "<init>", "(Ljava/lang/String;I)V", "Info", "Positive", "Negative", "Neutral", HttpHeaders.WARNING, "Esg", "Tip", "FeaturePrimary", "FeaturePrimaryInverted", "FeatureSecondary", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Style {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Style[] $VALUES;
        public static final Style Info = new Info("Info", 0);
        public static final Style Positive = new Positive("Positive", 1);
        public static final Style Negative = new Negative("Negative", 2);
        public static final Style Neutral = new Neutral("Neutral", 3);
        public static final Style Warning = new Warning(HttpHeaders.WARNING, 4);
        public static final Style Esg = new Esg("Esg", 5);
        public static final Style Tip = new Tip("Tip", 6);
        public static final Style FeaturePrimary = new FeaturePrimary("FeaturePrimary", 7);
        public static final Style FeaturePrimaryInverted = new FeaturePrimaryInverted("FeaturePrimaryInverted", 8);
        public static final Style FeatureSecondary = new FeatureSecondary("FeatureSecondary", 9);

        private static final /* synthetic */ Style[] $values() {
            return new Style[]{Info, Positive, Negative, Neutral, Warning, Esg, Tip, FeaturePrimary, FeaturePrimaryInverted, FeatureSecondary};
        }

        public /* synthetic */ Style(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i);
        }

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        public abstract long getBackgroundColor(Composer composer, int i);

        public abstract long getTextColor(Composer composer, int i);

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Info", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Info extends Style {
            Info(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-801903045);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)33@1360L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-801903045, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Info.<get-textColor> (MfTag.kt:33)");
                }
                long m12538getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getInfo().m12538getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12538getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(1412144701);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)36@1500L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1412144701, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Info.<get-backgroundColor> (MfTag.kt:36)");
                }
                long m12536getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getInfo().m12536getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12536getLightest0d7_KjU;
            }
        }

        private Style(String str, int i) {
        }

        static {
            Style[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Positive", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Positive extends Style {
            Positive(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(1900944539);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)40@1665L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1900944539, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Positive.<get-textColor> (MfTag.kt:40)");
                }
                long m12558getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12558getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(1126083229);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)43@1809L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1126083229, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Positive.<get-backgroundColor> (MfTag.kt:43)");
                }
                long m12556getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getPositive().m12556getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12556getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Negative", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Negative extends Style {
            Negative(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-1892496357);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)47@1978L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1892496357, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Negative.<get-textColor> (MfTag.kt:47)");
                }
                long m12548getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getNegative().m12548getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12548getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(1627609629);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)50@2122L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1627609629, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Negative.<get-backgroundColor> (MfTag.kt:50)");
                }
                long m12546getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getNegative().m12546getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12546getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Neutral", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Neutral extends Style {
            Neutral(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-443517695);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)54@2290L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-443517695, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Neutral.<get-textColor> (MfTag.kt:54)");
                }
                long m12588getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12588getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12588getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(114334595);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)57@2424L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(114334595, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Neutral.<get-backgroundColor> (MfTag.kt:57)");
                }
                long m12586getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12586getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12586getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Warning", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Warning extends Style {
            Warning(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-161104169);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)61@2582L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-161104169, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Warning.<get-textColor> (MfTag.kt:61)");
                }
                long m12578getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getWarning().m12578getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12578getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(396748121);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)64@2725L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(396748121, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Warning.<get-backgroundColor> (MfTag.kt:64)");
                }
                long m12576getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getWarning().m12576getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12576getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Esg", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Esg extends Style {
            Esg(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(955932701);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)68@2888L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(955932701, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Esg.<get-textColor> (MfTag.kt:68)");
                }
                long m12498getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getEsg().m12498getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12498getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(1338124447);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)71@3014L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1338124447, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Esg.<get-backgroundColor> (MfTag.kt:71)");
                }
                long m12496getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getEsg().m12496getLight0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12496getLight0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.Tip", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class Tip extends Style {
            Tip(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-450949159);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)75@3157L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-450949159, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Tip.<get-textColor> (MfTag.kt:75)");
                }
                long m12568getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getTip().m12568getStrong0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12568getStrong0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(-68757413);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)78@3296L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-68757413, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.Tip.<get-backgroundColor> (MfTag.kt:78)");
                }
                long m12566getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getTip().m12566getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12566getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.FeaturePrimary", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class FeaturePrimary extends Style {
            FeaturePrimary(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(1417552635);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)82@3466L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1417552635, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeaturePrimary.<get-textColor> (MfTag.kt:82)");
                }
                long m12506getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getPrimary().m12506getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12506getLightest0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(2028977661);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)85@3598L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2028977661, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeaturePrimary.<get-backgroundColor> (MfTag.kt:85)");
                }
                long m12507getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getPrimary().m12507getRegular0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12507getRegular0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.FeaturePrimaryInverted", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class FeaturePrimaryInverted extends Style {
            FeaturePrimaryInverted(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(1426748123);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)89@3766L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1426748123, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeaturePrimaryInverted.<get-textColor> (MfTag.kt:89)");
                }
                long m12507getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getPrimary().m12507getRegular0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12507getRegular0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(-231093795);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)92@3897L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-231093795, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeaturePrimaryInverted.<get-backgroundColor> (MfTag.kt:92)");
                }
                long m12506getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getPrimary().m12506getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12506getLightest0d7_KjU;
            }
        }

        /* compiled from: MfTag.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\bÊ\u0001\u0018\u00002\u00020\u0001R\u0014\u0010\u0002\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"com/moneyfarm/ds/composables/MfTag.Style.FeatureSecondary", "Lcom/moneyfarm/ds/composables/MfTag$Style;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor", "(Landroidx/compose/runtime/Composer;I)J", "backgroundColor", "getBackgroundColor", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        static final class FeatureSecondary extends Style {
            FeatureSecondary(String str, int i) {
                super(str, i, null);
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getTextColor(Composer composer, int i) {
                composer.startReplaceGroup(-194022085);
                ComposerKt.sourceInformation(composer, "C(<get-textColor>)96@4060L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-194022085, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeatureSecondary.<get-textColor> (MfTag.kt:96)");
                }
                long m12516getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getSecondary().m12516getLightest0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12516getLightest0d7_KjU;
            }

            @Override // com.moneyfarm.ds.composables.MfTag.Style
            public long getBackgroundColor(Composer composer, int i) {
                composer.startReplaceGroup(12042045);
                ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)99@4194L6:MfTag.kt#o4hur0");
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(12042045, i, -1, "com.moneyfarm.ds.composables.MfTag.Style.FeatureSecondary.<get-backgroundColor> (MfTag.kt:99)");
                }
                long m12517getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getFeature().getSecondary().m12517getRegular0d7_KjU();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer.endReplaceGroup();
                return m12517getRegular0d7_KjU;
            }
        }
    }

    /* renamed from: getIconSize-D9Ej5fM, reason: not valid java name */
    private final float m12100getIconSizeD9Ej5fM() {
        return Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM();
    }

    /* renamed from: getVerticalPadding-D9Ej5fM, reason: not valid java name */
    public final float m12101getVerticalPaddingD9Ej5fM() {
        return Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM();
    }

    public final void IconOnly(final Style style, Modifier modifier, final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> icon, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Composer startRestartGroup = composer.startRestartGroup(-656745039);
        ComposerKt.sourceInformation(startRestartGroup, "C(IconOnly)N(style,modifier,icon)119@4760L15,119@4792L6,117@4697L387:MfTag.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(icon) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= startRestartGroup.changed(this) ? 2048 : 1024;
        }
        if (!startRestartGroup.shouldExecute((i3 & 1171) != 1170, i3 & 1)) {
            startRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-656745039, i3, -1, "com.moneyfarm.ds.composables.MfTag.IconOnly (MfTag.kt:117)");
            }
            int i5 = i3 & 14;
            Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(PaddingKt.m1222paddingVpY3zN4(BackgroundKt.m645backgroundbw27NRU(modifier, style.getBackgroundColor(startRestartGroup, i5), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall()), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM()), Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
            int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
            Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1273size3ABfNKs);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
            if (!(startRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            startRestartGroup.startReusableNode();
            if (startRestartGroup.getInserting()) {
                startRestartGroup.createNode(constructor);
            } else {
                startRestartGroup.useNode();
            }
            Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
            Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
            if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
            }
            Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            final BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1044594391, "C126@5037L9,126@5048L30,126@4979L99:MfTag.kt#o4hur0");
            CompositionLocalKt.CompositionLocalProvider(ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(style.getTextColor(startRestartGroup, i5))), ComposableLambdaKt.rememberComposableLambda(1583138551, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTag$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IconOnly$lambda$1$lambda$0;
                    IconOnly$lambda$1$lambda$0 = MfTag.IconOnly$lambda$1$lambda$0(Function3.this, boxScopeInstance, (Composer) obj, ((Integer) obj2).intValue());
                    return IconOnly$lambda$1$lambda$0;
                }
            }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            startRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        final Modifier modifier2 = modifier;
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfTag$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit IconOnly$lambda$2;
                    IconOnly$lambda$2 = MfTag.IconOnly$lambda$2(MfTag.this, style, modifier2, icon, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return IconOnly$lambda$2;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit IconOnly$lambda$1$lambda$0(Function3 function3, BoxScope boxScope, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C127@5062L6:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583138551, i, -1, "com.moneyfarm.ds.composables.MfTag.IconOnly.<anonymous>.<anonymous> (MfTag.kt:127)");
            }
            function3.invoke(boxScope, composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void WithText(final Style style, Modifier modifier, Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function3, final Function2<? super Composer, ? super Integer, Unit> text, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        int i4;
        final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function32;
        MfTag mfTag;
        ScopeUpdateScope endRestartGroup;
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(text, "text");
        Composer startRestartGroup = composer.startRestartGroup(-2103398878);
        ComposerKt.sourceInformation(startRestartGroup, "C(WithText)N(style,modifier,icon,text)134@5308L15,134@5340L6,132@5245L814:MfTag.kt#o4hur0");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changed(style.ordinal()) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            modifier2 = modifier;
            i3 |= startRestartGroup.changed(modifier2) ? 32 : 16;
            i4 = i2 & 4;
            if (i4 == 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                function32 = function3;
                i3 |= startRestartGroup.changedInstance(function32) ? 256 : 128;
                if ((i & 3072) == 0) {
                    i3 |= startRestartGroup.changedInstance(text) ? 2048 : 1024;
                }
                if ((i & 24576) == 0) {
                    mfTag = this;
                    i3 |= startRestartGroup.changed(mfTag) ? 16384 : 8192;
                } else {
                    mfTag = this;
                }
                if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
                    startRestartGroup.skipToGroupEnd();
                } else {
                    if (i5 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if (i4 != 0) {
                        function32 = null;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-2103398878, i3, -1, "com.moneyfarm.ds.composables.MfTag.WithText (MfTag.kt:132)");
                    }
                    int i6 = i3 & 14;
                    Modifier m1224paddingqDBjuR0 = PaddingKt.m1224paddingqDBjuR0(BackgroundKt.m645backgroundbw27NRU(modifier2, style.getBackgroundColor(startRestartGroup, i6), MoneyfarmTheme.INSTANCE.getShapes(startRestartGroup, 6).getSmall()), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12348getXxsD9Ej5fM(), Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM());
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy rowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, startRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                    int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(startRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = startRestartGroup.getCurrentCompositionLocalMap();
                    Modifier materializeModifier = ComposedModifierKt.materializeModifier(startRestartGroup, m1224paddingqDBjuR0);
                    Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                    if (!(startRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    startRestartGroup.startReusableNode();
                    if (startRestartGroup.getInserting()) {
                        startRestartGroup.createNode(constructor);
                    } else {
                        startRestartGroup.useNode();
                    }
                    Composer m5397constructorimpl = Updater.m5397constructorimpl(startRestartGroup);
                    Updater.m5404setimpl(m5397constructorimpl, rowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                    if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                        m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                        m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                    }
                    Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(startRestartGroup, 579775189, "C144@5706L10,145@5770L9,146@5790L263,143@5629L424:MfTag.kt#o4hur0");
                    CompositionLocalKt.CompositionLocalProvider((ProvidedValue<?>[]) new ProvidedValue[]{TextKt.getLocalTextStyle().provides(MoneyfarmTheme.INSTANCE.getTypography(startRestartGroup, 6).getLabel3()), ContentColorKt.getLocalContentColor().provides(Color.m6094boximpl(style.getTextColor(startRestartGroup, i6)))}, ComposableLambdaKt.rememberComposableLambda(-548688314, true, new Function2() { // from class: com.moneyfarm.ds.composables.MfTag$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit WithText$lambda$5$lambda$4;
                            WithText$lambda$5$lambda$4 = MfTag.WithText$lambda$5$lambda$4(Function3.this, text, (Composer) obj, ((Integer) obj2).intValue());
                            return WithText$lambda$5$lambda$4;
                        }
                    }, startRestartGroup, 54), startRestartGroup, ProvidedValue.$stable | 48);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    startRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                final Modifier modifier3 = modifier2;
                final Function3<? super BoxScope, ? super Composer, ? super Integer, Unit> function33 = function32;
                endRestartGroup = startRestartGroup.endRestartGroup();
                if (endRestartGroup != null) {
                    final MfTag mfTag2 = mfTag;
                    endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.composables.MfTag$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            Unit WithText$lambda$6;
                            WithText$lambda$6 = MfTag.WithText$lambda$6(MfTag.this, style, modifier3, function33, text, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            return WithText$lambda$6;
                        }
                    });
                    return;
                }
                return;
            }
            function32 = function3;
            if ((i & 3072) == 0) {
            }
            if ((i & 24576) == 0) {
            }
            if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            }
            final Modifier modifier32 = modifier2;
            final Function3 function332 = function32;
            endRestartGroup = startRestartGroup.endRestartGroup();
            if (endRestartGroup != null) {
            }
        }
        modifier2 = modifier;
        i4 = i2 & 4;
        if (i4 == 0) {
        }
        function32 = function3;
        if ((i & 3072) == 0) {
        }
        if ((i & 24576) == 0) {
        }
        if (!startRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
        }
        final Modifier modifier322 = modifier2;
        final Function3 function3322 = function32;
        endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit WithText$lambda$5$lambda$4(Function3 function3, Function2 function2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C153@5970L54,154@6037L6:MfTag.kt#o4hur0");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-548688314, i, -1, "com.moneyfarm.ds.composables.MfTag.WithText.<anonymous>.<anonymous> (MfTag.kt:147)");
            }
            if (function3 == null) {
                composer.startReplaceGroup(671990600);
            } else {
                composer.startReplaceGroup(671990601);
                ComposerKt.sourceInformation(composer, "*148@5832L111");
                Modifier m1273size3ABfNKs = SizeKt.m1273size3ABfNKs(Modifier.INSTANCE, Dimens.IconSize.INSTANCE.m12336getUniconExtraSmallD9Ej5fM());
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy maybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)P(!1,2)80@3267L27,83@3433L360:Layout.kt#80mrfh");
                int hashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier materializeModifier = ComposedModifierKt.materializeModifier(composer, m1273size3ABfNKs);
                Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)399@15590L9:Composables.kt#9igjgp");
                if (!(composer.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer.startReusableNode();
                if (composer.getInserting()) {
                    composer.createNode(constructor);
                } else {
                    composer.useNode();
                }
                Composer m5397constructorimpl = Updater.m5397constructorimpl(composer);
                Updater.m5404setimpl(m5397constructorimpl, maybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m5404setimpl(m5397constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Function2<ComposeUiNode, Integer, Unit> setCompositeKeyHash = ComposeUiNode.INSTANCE.getSetCompositeKeyHash();
                if (m5397constructorimpl.getInserting() || !Intrinsics.areEqual(m5397constructorimpl.rememberedValue(), Integer.valueOf(hashCode))) {
                    m5397constructorimpl.updateRememberedValue(Integer.valueOf(hashCode));
                    m5397constructorimpl.apply(Integer.valueOf(hashCode), setCompositeKeyHash);
                }
                Updater.m5404setimpl(m5397constructorimpl, materializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                function3.invoke(BoxScopeInstance.INSTANCE, composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
            }
            composer.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m1278width3ABfNKs(Modifier.INSTANCE, Dimens.Spacing.INSTANCE.m12350getXxxsD9Ej5fM()), composer, 6);
            function2.invoke(composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
