package com.moneyfarm.ds.composables;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.text.TextStyle;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.caverock.androidsvg.SVGParser;
import com.moneyfarm.ds.theme.Dimens;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: FAQList.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u000f2\u00020\u0001:\u0002\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/FaqListStyle;", "", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "getTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "textColor", "Landroidx/compose/ui/graphics/Color;", "getTextColor-0d7_KjU", "()J", "sizeMode", "Lcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;", "getSizeMode", "()Lcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;", "SizeMode", "Companion", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface FaqListStyle {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    SizeMode getSizeMode();

    /* renamed from: getTextColor-0d7_KjU, reason: not valid java name */
    long getTextColor();

    TextStyle getTextStyle();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FAQList.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ds/composables/FaqListStyle$SizeMode;", "", "dp", "Landroidx/compose/ui/unit/Dp;", "<init>", "(Ljava/lang/String;IF)V", "getDp-D9Ej5fM", "()F", "F", "Padding", "Height", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class SizeMode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SizeMode[] $VALUES;
        private final float dp;
        public static final SizeMode Padding = new SizeMode("Padding", 0, Dimens.Spacing.INSTANCE.m12343getMD9Ej5fM());
        public static final SizeMode Height = new SizeMode("Height", 1, Dimens.Spacing.INSTANCE.m12351getXxxxlD9Ej5fM());

        private static final /* synthetic */ SizeMode[] $values() {
            return new SizeMode[]{Padding, Height};
        }

        public static EnumEntries<SizeMode> getEntries() {
            return $ENTRIES;
        }

        public static SizeMode valueOf(String str) {
            return (SizeMode) Enum.valueOf(SizeMode.class, str);
        }

        public static SizeMode[] values() {
            return (SizeMode[]) $VALUES.clone();
        }

        private SizeMode(String str, int i, float f) {
            this.dp = f;
        }

        /* renamed from: getDp-D9Ej5fM, reason: not valid java name and from getter */
        public final float getDp() {
            return this.dp;
        }

        static {
            SizeMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: FAQList.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006J\r\u0010\b\u001a\u00020\u0005H\u0007¢\u0006\u0002\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ds/composables/FaqListStyle$Companion;", "", "<init>", "()V", "default", "Lcom/moneyfarm/ds/composables/FaqListStyle;", "(Landroidx/compose/runtime/Composer;I)Lcom/moneyfarm/ds/composables/FaqListStyle;", SVGParser.XML_STYLESHEET_ATTR_ALTERNATE, "body2WithPadding", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        /* renamed from: default, reason: not valid java name */
        public final FaqListStyle m12029default(Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, -1897939399, "C(default)38@1319L10,39@1376L6:FAQList.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1897939399, i, -1, "com.moneyfarm.ds.composables.FaqListStyle.Companion.default (FAQList.kt:37)");
            }
            FaqListStyleImpl faqListStyleImpl = new FaqListStyleImpl(MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody2(), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getTitle().m12689getRegular0d7_KjU(), SizeMode.Height, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return faqListStyleImpl;
        }

        public final FaqListStyle alternate(Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, 1174310322, "C(alternate)45@1570L10,46@1627L6:FAQList.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1174310322, i, -1, "com.moneyfarm.ds.composables.FaqListStyle.Companion.alternate (FAQList.kt:44)");
            }
            FaqListStyleImpl faqListStyleImpl = new FaqListStyleImpl(MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody1(), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU(), SizeMode.Padding, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return faqListStyleImpl;
        }

        public final FaqListStyle body2WithPadding(Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, -2134140209, "C(body2WithPadding)52@1829L10,53@1886L6:FAQList.kt#o4hur0");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2134140209, i, -1, "com.moneyfarm.ds.composables.FaqListStyle.Companion.body2WithPadding (FAQList.kt:51)");
            }
            FaqListStyleImpl faqListStyleImpl = new FaqListStyleImpl(MoneyfarmTheme.INSTANCE.getTypography(composer, 6).getBody2(), MoneyfarmTheme.INSTANCE.getColors(composer, 6).getText().getLabel().m12666getRegular0d7_KjU(), SizeMode.Padding, null);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return faqListStyleImpl;
        }
    }
}
