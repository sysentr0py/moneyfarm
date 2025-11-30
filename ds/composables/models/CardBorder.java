package com.moneyfarm.ds.composables.models;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.webkit.Profile;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: CardBorder.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bR\u0014\u0010\u0002\u001a\u00020\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0003\t\n\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardBorder;", "", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "getBorderStroke", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "None", Profile.DEFAULT_PROFILE_NAME, TypedValues.Custom.NAME, "Lcom/moneyfarm/ds/composables/models/CardBorder$Custom;", "Lcom/moneyfarm/ds/composables/models/CardBorder$Default;", "Lcom/moneyfarm/ds/composables/models/CardBorder$None;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface CardBorder {
    BorderStroke getBorderStroke(Composer composer, int i);

    /* compiled from: CardBorder.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardBorder$None;", "Lcom/moneyfarm/ds/composables/models/CardBorder;", "<init>", "()V", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "getColor", "(Landroidx/compose/runtime/Composer;I)J", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "getBorderStroke", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class None implements CardBorder {
        public static final int $stable = 0;
        public static final None INSTANCE = new None();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof None)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return 2060040520;
        }

        public String toString() {
            return "None";
        }

        private None() {
        }

        public final long getColor(Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, -466573418, "C(<get-color>):CardBorder.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-466573418, i, -1, "com.moneyfarm.ds.composables.models.CardBorder.None.<get-color> (CardBorder.kt:18)");
            }
            long m6139getTransparent0d7_KjU = Color.INSTANCE.m6139getTransparent0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return m6139getTransparent0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.models.CardBorder
        public BorderStroke getBorderStroke(Composer composer, int i) {
            composer.startReplaceGroup(1491388025);
            ComposerKt.sourceInformation(composer, "C(<get-borderStroke>)22@662L5:CardBorder.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1491388025, i, -1, "com.moneyfarm.ds.composables.models.CardBorder.None.<get-borderStroke> (CardBorder.kt:22)");
            }
            BorderStroke m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(0), getColor(composer, i & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m676BorderStrokecXLIe8U;
        }
    }

    /* compiled from: CardBorder.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardBorder$Default;", "Lcom/moneyfarm/ds/composables/models/CardBorder;", "<init>", "()V", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "getColor", "(Landroidx/compose/runtime/Composer;I)J", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "getBorderStroke", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Default implements CardBorder {
        public static final int $stable = 0;
        public static final Default INSTANCE = new Default();

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Default)) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return -699346383;
        }

        public String toString() {
            return Profile.DEFAULT_PROFILE_NAME;
        }

        private Default() {
        }

        public final long getColor(Composer composer, int i) {
            ComposerKt.sourceInformationMarkerStart(composer, 2107248957, "C(<get-color>)28@799L6:CardBorder.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2107248957, i, -1, "com.moneyfarm.ds.composables.models.CardBorder.Default.<get-color> (CardBorder.kt:28)");
            }
            long m12585getLight0d7_KjU = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getNeutral().m12585getLight0d7_KjU();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            return m12585getLight0d7_KjU;
        }

        @Override // com.moneyfarm.ds.composables.models.CardBorder
        public BorderStroke getBorderStroke(Composer composer, int i) {
            composer.startReplaceGroup(1785750394);
            ComposerKt.sourceInformation(composer, "C(<get-borderStroke>)31@943L5:CardBorder.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1785750394, i, -1, "com.moneyfarm.ds.composables.models.CardBorder.Default.<get-borderStroke> (CardBorder.kt:31)");
            }
            BorderStroke m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(Dp.m8848constructorimpl(1), getColor(composer, i & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m676BorderStrokecXLIe8U;
        }
    }

    /* compiled from: CardBorder.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000f8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/ds/composables/models/CardBorder$Custom;", "Lcom/moneyfarm/ds/composables/models/CardBorder;", TypedValues.Custom.S_COLOR, "Landroidx/compose/ui/graphics/Color;", "width", "Landroidx/compose/ui/unit/Dp;", "<init>", "(JFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getColor-0d7_KjU", "()J", "J", "getWidth-D9Ej5fM", "()F", "F", "borderStroke", "Landroidx/compose/foundation/BorderStroke;", "getBorderStroke", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/BorderStroke;", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class Custom implements CardBorder {
        public static final int $stable = 0;
        private final long color;
        private final float width;

        public /* synthetic */ Custom(long j, float f, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, f);
        }

        private Custom(long j, float f) {
            this.color = j;
            this.width = f;
        }

        /* renamed from: getColor-0d7_KjU, reason: not valid java name and from getter */
        public final long getColor() {
            return this.color;
        }

        /* renamed from: getWidth-D9Ej5fM, reason: not valid java name and from getter */
        public final float getWidth() {
            return this.width;
        }

        @Override // com.moneyfarm.ds.composables.models.CardBorder
        public BorderStroke getBorderStroke(Composer composer, int i) {
            composer.startReplaceGroup(586554418);
            ComposerKt.sourceInformation(composer, "C(<get-borderStroke>):CardBorder.kt#513gic");
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(586554418, i, -1, "com.moneyfarm.ds.composables.models.CardBorder.Custom.<get-borderStroke> (CardBorder.kt:37)");
            }
            BorderStroke m676BorderStrokecXLIe8U = BorderStrokeKt.m676BorderStrokecXLIe8U(this.width, this.color);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer.endReplaceGroup();
            return m676BorderStrokecXLIe8U;
        }

        public /* synthetic */ Custom(long j, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(j, (i & 2) != 0 ? Dp.m8848constructorimpl(1) : f, null);
        }
    }
}
