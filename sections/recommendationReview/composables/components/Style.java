package com.moneyfarm.sections.recommendationReview.composables.components;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RiskLevelSelector.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B/\b\u0002\u0012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005\u0012\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001e\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/recommendationReview/composables/components/Style;", "", "textColor", "Lkotlin/Function0;", "Landroidx/compose/ui/graphics/Color;", "Landroidx/compose/runtime/Composable;", "backgroundColor", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "getTextColor", "()Lkotlin/jvm/functions/Function2;", "Lkotlin/jvm/functions/Function2;", "getBackgroundColor", Profile.DEFAULT_PROFILE_NAME, "Suggested", "Recommended", "Disabled", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class Style {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Style[] $VALUES;
    private final Function2<Composer, Integer, Color> backgroundColor;
    private final Function2<Composer, Integer, Color> textColor;
    public static final Style Default = new Style(Profile.DEFAULT_PROFILE_NAME, 0, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20773invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20773invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(807527074);
            ComposerKt.sourceInformation(composer, "C28@1235L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(807527074, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:28)");
            }
            long m12666getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12666getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12666getRegular0d7_KjU;
        }
    }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.2
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20774invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20774invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(-1131012223);
            ComposerKt.sourceInformation(composer, "C28@1281L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1131012223, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:28)");
            }
            long m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getSpace().getSurface().m12638getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12638getRegular0d7_KjU;
        }
    });
    public static final Style Suggested = new Style("Suggested", 1, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.3
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20775invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20775invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(1931579968);
            ComposerKt.sourceInformation(composer, "C29@1345L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1931579968, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:29)");
            }
            long m12596getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getOnFeedback().m12596getLightest0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12596getLightest0d7_KjU;
        }
    }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.4
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20776invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20776invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(-1283845281);
            ComposerKt.sourceInformation(composer, "C29@1404L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1283845281, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:29)");
            }
            long m12556getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getPositive().m12556getLightest0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12556getLightest0d7_KjU;
        }
    });
    public static final Style Recommended = new Style("Recommended", 2, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.5
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20777invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20777invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(-769681592);
            ComposerKt.sourceInformation(composer, "C30@1487L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-769681592, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:30)");
            }
            long m12598getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getOnFeedback().m12598getStrong0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12598getStrong0d7_KjU;
        }
    }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.6
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20778invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20778invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(1583107239);
            ComposerKt.sourceInformation(composer, "C30@1544L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583107239, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:30)");
            }
            long m12558getStrong0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getFeedback().getPositive().m12558getStrong0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12558getStrong0d7_KjU;
        }
    });
    public static final Style Disabled = new Style("Disabled", 3, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.7
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20779invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20779invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(-1117759055);
            ComposerKt.sourceInformation(composer, "C31@1622L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1117759055, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:31)");
            }
            long m12662getLighter0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getText().getLabel().m12662getLighter0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12662getLighter0d7_KjU;
        }
    }, new Function2<Composer, Integer, Color>() { // from class: com.moneyfarm.sections.recommendationReview.composables.components.Style.8
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Color invoke(Composer composer, Integer num) {
            return Color.m6094boximpl(m20780invokeWaAFU9c(composer, num.intValue()));
        }

        /* renamed from: invoke-WaAFU9c, reason: not valid java name */
        public final long m20780invokeWaAFU9c(Composer composer, int i) {
            composer.startReplaceGroup(-1082935118);
            ComposerKt.sourceInformation(composer, "C31@1668L6:RiskLevelSelector.kt#c2yee8");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1082935118, i, -1, "com.moneyfarm.sections.recommendationReview.composables.components.Style.<anonymous> (RiskLevelSelector.kt:31)");
            }
            long m12586getLightest0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, MoneyfarmTheme.$stable).getInterface().getNeutral().m12586getLightest0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12586getLightest0d7_KjU;
        }
    });

    private static final /* synthetic */ Style[] $values() {
        return new Style[]{Default, Suggested, Recommended, Disabled};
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

    private Style(String str, int i, Function2 function2, Function2 function22) {
        this.textColor = function2;
        this.backgroundColor = function22;
    }

    public final Function2<Composer, Integer, Color> getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Function2<Composer, Integer, Color> getTextColor() {
        return this.textColor;
    }

    static {
        Style[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
    }
}
