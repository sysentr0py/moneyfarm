package com.moneyfarm.ds.composables.models;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* compiled from: CardStyle.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0006\u0007\b\tR\u0014\u0010\u0002\u001a\u00020\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0004\n\u000b\f\r¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardStyle;", "", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "getBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "Primary", "Surface", "Tertiary", TypedValues.Custom.NAME, "Lcom/moneyfarm/ds/composables/models/CardStyle$Custom;", "Lcom/moneyfarm/ds/composables/models/CardStyle$Primary;", "Lcom/moneyfarm/ds/composables/models/CardStyle$Surface;", "Lcom/moneyfarm/ds/composables/models/CardStyle$Tertiary;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface CardStyle {
    long getBackgroundColor(Composer composer, int i);

    /* compiled from: CardStyle.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardStyle$Primary;", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "<init>", "()V", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "getBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Primary implements CardStyle {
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
            return 1289094291;
        }

        public String toString() {
            return "Primary";
        }

        private Primary() {
        }

        @Override // com.moneyfarm.ds.composables.models.CardStyle
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(1615232054);
            ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)14@429L6:CardStyle.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1615232054, i, -1, "com.moneyfarm.ds.composables.models.CardStyle.Primary.<get-backgroundColor> (CardStyle.kt:14)");
            }
            long m12618getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getPrimary().m12618getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12618getRegular0d7_KjU;
        }
    }

    /* compiled from: CardStyle.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardStyle$Surface;", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "<init>", "()V", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "getBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Surface implements CardStyle {
        public static final int $stable = 0;
        public static final Surface INSTANCE = new Surface();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Surface)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -249371842;
        }

        public String toString() {
            return "Surface";
        }

        private Surface() {
        }

        @Override // com.moneyfarm.ds.composables.models.CardStyle
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(1140615457);
            ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)19@594L6:CardStyle.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1140615457, i, -1, "com.moneyfarm.ds.composables.models.CardStyle.Surface.<get-backgroundColor> (CardStyle.kt:19)");
            }
            long m12638getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getSurface().m12638getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12638getRegular0d7_KjU;
        }
    }

    /* compiled from: CardStyle.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u00058WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardStyle$Tertiary;", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "<init>", "()V", "backgroundColor", "Landroidx/compose/ui/graphics/Color;", "getBackgroundColor", "(Landroidx/compose/runtime/Composer;I)J", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Tertiary implements CardStyle {
        public static final int $stable = 0;
        public static final Tertiary INSTANCE = new Tertiary();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Tertiary)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 1300227041;
        }

        public String toString() {
            return "Tertiary";
        }

        private Tertiary() {
        }

        @Override // com.moneyfarm.ds.composables.models.CardStyle
        public long getBackgroundColor(Composer composer, int i) {
            composer.startReplaceGroup(1310449824);
            ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>)24@760L6:CardStyle.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1310449824, i, -1, "com.moneyfarm.ds.composables.models.CardStyle.Tertiary.<get-backgroundColor> (CardStyle.kt:24)");
            }
            long m12646getRegular0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getSpace().getTertiary().m12646getRegular0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m12646getRegular0d7_KjU;
        }
    }

    /* compiled from: CardStyle.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00038WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardStyle$Custom;", "Lcom/moneyfarm/ds/composables/models/CardStyle;", "colorProvider", "Landroidx/compose/ui/graphics/Color;", "constructor-impl", "(J)J", "J", "backgroundColor", "getBackgroundColor", "(JLandroidx/compose/runtime/Composer;I)J", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(J)I", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @JvmInline
    /* loaded from: classes9.dex */
    public static final class Custom implements CardStyle {
        private final long colorProvider;

        /* renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ Custom m12300boximpl(long j) {
            return new Custom(j);
        }

        /* renamed from: constructor-impl, reason: not valid java name */
        public static long m12301constructorimpl(long j) {
            return j;
        }

        /* renamed from: equals-impl, reason: not valid java name */
        public static boolean m12302equalsimpl(long j, Object obj) {
            return (obj instanceof Custom) && Color.m6105equalsimpl0(j, ((Custom) obj).getColorProvider());
        }

        /* renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m12303equalsimpl0(long j, long j2) {
            return Color.m6105equalsimpl0(j, j2);
        }

        /* renamed from: hashCode-impl, reason: not valid java name */
        public static int m12304hashCodeimpl(long j) {
            return Color.m6111hashCodeimpl(j);
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m12305toStringimpl(long j) {
            return "Custom(colorProvider=" + Color.m6112toStringimpl(j) + ")";
        }

        public boolean equals(Object obj) {
            return m12302equalsimpl(this.colorProvider, obj);
        }

        public int hashCode() {
            return m12304hashCodeimpl(this.colorProvider);
        }

        public String toString() {
            return m12305toStringimpl(this.colorProvider);
        }

        /* renamed from: unbox-impl, reason: not valid java name and from getter */
        public final /* synthetic */ long getColorProvider() {
            return this.colorProvider;
        }

        private /* synthetic */ Custom(long j) {
            this.colorProvider = j;
        }

        public static long getBackgroundColor(long j, Composer composer, int i) {
            composer.startReplaceGroup(2064055359);
            ComposerKt.sourceInformation(composer, "C(<get-backgroundColor>):CardStyle.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2064055359, i, -1, "com.moneyfarm.ds.composables.models.CardStyle.Custom.<get-backgroundColor> (CardStyle.kt:31)");
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return j;
        }

        @Override // com.moneyfarm.ds.composables.models.CardStyle
        public long getBackgroundColor(Composer composer, int i) {
            return getBackgroundColor(this.colorProvider, composer, i);
        }
    }
}
