package com.moneyfarm.ds.theme;

import androidx.compose.ui.graphics.Color;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.common.net.HttpHeaders;
import com.moneyfarm.data.p002enum.InvestmentStyleKt;
import com.onfido.android.sdk.capture.component.active.video.capture.presentation.capture.view.headturn.OnfidoAnimWebView;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmColors.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0007/012345B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003JO\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00066"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors;", "", "space", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space;", "accent", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent;", "interface", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface;", "feature", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature;", "chart", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart;", "allocation", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation;", "text", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text;)V", "getSpace", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space;", "getAccent", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent;", "getInterface", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface;", "getFeature", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature;", "getChart", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart;", "getAllocation", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation;", "getText", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Space", "Accent", "Interface", "Feature", "Chart", "Allocation", "Text", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MoneyfarmColors {
    public static final int $stable = 0;
    private final Accent accent;
    private final Allocation allocation;
    private final Chart chart;
    private final Feature feature;
    private final Interface interface;
    private final Space space;
    private final Text text;

    public static /* synthetic */ MoneyfarmColors copy$default(MoneyfarmColors moneyfarmColors, Space space, Accent accent, Interface r3, Feature feature, Chart chart, Allocation allocation, Text text, int i, Object obj) {
        if ((i & 1) != 0) {
            space = moneyfarmColors.space;
        }
        if ((i & 2) != 0) {
            accent = moneyfarmColors.accent;
        }
        if ((i & 4) != 0) {
            r3 = moneyfarmColors.interface;
        }
        if ((i & 8) != 0) {
            feature = moneyfarmColors.feature;
        }
        if ((i & 16) != 0) {
            chart = moneyfarmColors.chart;
        }
        if ((i & 32) != 0) {
            allocation = moneyfarmColors.allocation;
        }
        if ((i & 64) != 0) {
            text = moneyfarmColors.text;
        }
        Allocation allocation2 = allocation;
        Text text2 = text;
        Chart chart2 = chart;
        Interface r5 = r3;
        return moneyfarmColors.copy(space, accent, r5, feature, chart2, allocation2, text2);
    }

    /* renamed from: component1, reason: from getter */
    public final Space getSpace() {
        return this.space;
    }

    /* renamed from: component2, reason: from getter */
    public final Accent getAccent() {
        return this.accent;
    }

    /* renamed from: component3, reason: from getter */
    public final Interface getInterface() {
        return this.interface;
    }

    /* renamed from: component4, reason: from getter */
    public final Feature getFeature() {
        return this.feature;
    }

    /* renamed from: component5, reason: from getter */
    public final Chart getChart() {
        return this.chart;
    }

    /* renamed from: component6, reason: from getter */
    public final Allocation getAllocation() {
        return this.allocation;
    }

    /* renamed from: component7, reason: from getter */
    public final Text getText() {
        return this.text;
    }

    public final MoneyfarmColors copy(Space space, Accent accent, Interface r12, Feature feature, Chart chart, Allocation allocation, Text text) {
        Intrinsics.checkNotNullParameter(space, "space");
        Intrinsics.checkNotNullParameter(accent, "accent");
        Intrinsics.checkNotNullParameter(r12, "interface");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(allocation, "allocation");
        Intrinsics.checkNotNullParameter(text, "text");
        return new MoneyfarmColors(space, accent, r12, feature, chart, allocation, text);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoneyfarmColors)) {
            return false;
        }
        MoneyfarmColors moneyfarmColors = (MoneyfarmColors) other;
        return Intrinsics.areEqual(this.space, moneyfarmColors.space) && Intrinsics.areEqual(this.accent, moneyfarmColors.accent) && Intrinsics.areEqual(this.interface, moneyfarmColors.interface) && Intrinsics.areEqual(this.feature, moneyfarmColors.feature) && Intrinsics.areEqual(this.chart, moneyfarmColors.chart) && Intrinsics.areEqual(this.allocation, moneyfarmColors.allocation) && Intrinsics.areEqual(this.text, moneyfarmColors.text);
    }

    public int hashCode() {
        return (((((((((((this.space.hashCode() * 31) + this.accent.hashCode()) * 31) + this.interface.hashCode()) * 31) + this.feature.hashCode()) * 31) + this.chart.hashCode()) * 31) + this.allocation.hashCode()) * 31) + this.text.hashCode();
    }

    public String toString() {
        return "MoneyfarmColors(space=" + this.space + ", accent=" + this.accent + ", interface=" + this.interface + ", feature=" + this.feature + ", chart=" + this.chart + ", allocation=" + this.allocation + ", text=" + this.text + ")";
    }

    public MoneyfarmColors(Space space, Accent accent, Interface r4, Feature feature, Chart chart, Allocation allocation, Text text) {
        Intrinsics.checkNotNullParameter(space, "space");
        Intrinsics.checkNotNullParameter(accent, "accent");
        Intrinsics.checkNotNullParameter(r4, "interface");
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(chart, "chart");
        Intrinsics.checkNotNullParameter(allocation, "allocation");
        Intrinsics.checkNotNullParameter(text, "text");
        this.space = space;
        this.accent = accent;
        this.interface = r4;
        this.feature = feature;
        this.chart = chart;
        this.allocation = allocation;
        this.text = text;
    }

    public final Accent getAccent() {
        return this.accent;
    }

    public final Allocation getAllocation() {
        return this.allocation;
    }

    public final Chart getChart() {
        return this.chart;
    }

    public final Feature getFeature() {
        return this.feature;
    }

    public final Interface getInterface() {
        return this.interface;
    }

    public final Space getSpace() {
        return this.space;
    }

    public final Text getText() {
        return this.text;
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001:\u0007/012345B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\t\u0010\"\u001a\u00020\u0007HÆ\u0003J\t\u0010#\u001a\u00020\tHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\rHÆ\u0003J\t\u0010&\u001a\u00020\u000fHÆ\u0003JO\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fHÆ\u0001J\u0013\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010+\u001a\u00020,HÖ\u0001J\t\u0010-\u001a\u00020.HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00066"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space;", "", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Secondary;", "tertiary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Tertiary;", "reversed", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Reversed;", "surface", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Surface;", "overlay", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Overlay;", "onOverlay", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$OnOverlay;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Secondary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Tertiary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Reversed;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Surface;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Overlay;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$OnOverlay;)V", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Secondary;", "getTertiary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Tertiary;", "getReversed", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Reversed;", "getSurface", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Surface;", "getOverlay", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Overlay;", "getOnOverlay", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$OnOverlay;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Primary", "Secondary", "Tertiary", "Reversed", "Surface", "Overlay", "OnOverlay", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Space {
        public static final int $stable = 0;
        private final OnOverlay onOverlay;
        private final Overlay overlay;
        private final Primary primary;
        private final Reversed reversed;
        private final Secondary secondary;
        private final Surface surface;
        private final Tertiary tertiary;

        public static /* synthetic */ Space copy$default(Space space, Primary primary, Secondary secondary, Tertiary tertiary, Reversed reversed, Surface surface, Overlay overlay, OnOverlay onOverlay, int i, Object obj) {
            if ((i & 1) != 0) {
                primary = space.primary;
            }
            if ((i & 2) != 0) {
                secondary = space.secondary;
            }
            if ((i & 4) != 0) {
                tertiary = space.tertiary;
            }
            if ((i & 8) != 0) {
                reversed = space.reversed;
            }
            if ((i & 16) != 0) {
                surface = space.surface;
            }
            if ((i & 32) != 0) {
                overlay = space.overlay;
            }
            if ((i & 64) != 0) {
                onOverlay = space.onOverlay;
            }
            Overlay overlay2 = overlay;
            OnOverlay onOverlay2 = onOverlay;
            Surface surface2 = surface;
            Tertiary tertiary2 = tertiary;
            return space.copy(primary, secondary, tertiary2, reversed, surface2, overlay2, onOverlay2);
        }

        /* renamed from: component1, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: component2, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        /* renamed from: component3, reason: from getter */
        public final Tertiary getTertiary() {
            return this.tertiary;
        }

        /* renamed from: component4, reason: from getter */
        public final Reversed getReversed() {
            return this.reversed;
        }

        /* renamed from: component5, reason: from getter */
        public final Surface getSurface() {
            return this.surface;
        }

        /* renamed from: component6, reason: from getter */
        public final Overlay getOverlay() {
            return this.overlay;
        }

        /* renamed from: component7, reason: from getter */
        public final OnOverlay getOnOverlay() {
            return this.onOverlay;
        }

        public final Space copy(Primary primary, Secondary secondary, Tertiary tertiary, Reversed reversed, Surface surface, Overlay overlay, OnOverlay onOverlay) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            Intrinsics.checkNotNullParameter(tertiary, "tertiary");
            Intrinsics.checkNotNullParameter(reversed, "reversed");
            Intrinsics.checkNotNullParameter(surface, "surface");
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            Intrinsics.checkNotNullParameter(onOverlay, "onOverlay");
            return new Space(primary, secondary, tertiary, reversed, surface, overlay, onOverlay);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Space)) {
                return false;
            }
            Space space = (Space) other;
            return Intrinsics.areEqual(this.primary, space.primary) && Intrinsics.areEqual(this.secondary, space.secondary) && Intrinsics.areEqual(this.tertiary, space.tertiary) && Intrinsics.areEqual(this.reversed, space.reversed) && Intrinsics.areEqual(this.surface, space.surface) && Intrinsics.areEqual(this.overlay, space.overlay) && Intrinsics.areEqual(this.onOverlay, space.onOverlay);
        }

        public int hashCode() {
            return (((((((((((this.primary.hashCode() * 31) + this.secondary.hashCode()) * 31) + this.tertiary.hashCode()) * 31) + this.reversed.hashCode()) * 31) + this.surface.hashCode()) * 31) + this.overlay.hashCode()) * 31) + this.onOverlay.hashCode();
        }

        public String toString() {
            return "Space(primary=" + this.primary + ", secondary=" + this.secondary + ", tertiary=" + this.tertiary + ", reversed=" + this.reversed + ", surface=" + this.surface + ", overlay=" + this.overlay + ", onOverlay=" + this.onOverlay + ")";
        }

        public Space(Primary primary, Secondary secondary, Tertiary tertiary, Reversed reversed, Surface surface, Overlay overlay, OnOverlay onOverlay) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            Intrinsics.checkNotNullParameter(tertiary, "tertiary");
            Intrinsics.checkNotNullParameter(reversed, "reversed");
            Intrinsics.checkNotNullParameter(surface, "surface");
            Intrinsics.checkNotNullParameter(overlay, "overlay");
            Intrinsics.checkNotNullParameter(onOverlay, "onOverlay");
            this.primary = primary;
            this.secondary = secondary;
            this.tertiary = tertiary;
            this.reversed = reversed;
            this.surface = surface;
            this.overlay = overlay;
            this.onOverlay = onOverlay;
        }

        public final OnOverlay getOnOverlay() {
            return this.onOverlay;
        }

        public final Overlay getOverlay() {
            return this.overlay;
        }

        public final Primary getPrimary() {
            return this.primary;
        }

        public final Reversed getReversed() {
            return this.reversed;
        }

        public final Secondary getSecondary() {
            return this.secondary;
        }

        public final Surface getSurface() {
            return this.surface;
        }

        public final Tertiary getTertiary() {
            return this.tertiary;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Primary;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Primary {
            public static final int $stable = 0;
            private final long regular;

            public /* synthetic */ Primary(long j, DefaultConstructorMarker defaultConstructorMarker) {
                this(j);
            }

            /* renamed from: copy-8_81llA$default, reason: not valid java name */
            public static /* synthetic */ Primary m12615copy8_81llA$default(Primary primary, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = primary.regular;
                }
                return primary.m12617copy8_81llA(j);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: copy-8_81llA, reason: not valid java name */
            public final Primary m12617copy8_81llA(long regular) {
                return new Primary(regular, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Primary) && Color.m6105equalsimpl0(this.regular, ((Primary) other).regular);
            }

            public int hashCode() {
                return Color.m6111hashCodeimpl(this.regular);
            }

            public String toString() {
                return "Primary(regular=" + Color.m6112toStringimpl(this.regular) + ")";
            }

            private Primary(long j) {
                this.regular = j;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12618getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Secondary;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "gradient100", "gradient0", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getGradient100-0d7_KjU", "getGradient0-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Secondary {
            public static final int $stable = 0;
            private final long gradient0;
            private final long gradient100;
            private final long regular;

            public /* synthetic */ Secondary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Secondary m12627copyysEtTa8$default(Secondary secondary, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = secondary.regular;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = secondary.gradient100;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = secondary.gradient0;
                }
                return secondary.m12631copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient100() {
                return this.gradient100;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient0() {
                return this.gradient0;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Secondary m12631copyysEtTa8(long regular, long gradient100, long gradient0) {
                return new Secondary(regular, gradient100, gradient0, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secondary)) {
                    return false;
                }
                Secondary secondary = (Secondary) other;
                return Color.m6105equalsimpl0(this.regular, secondary.regular) && Color.m6105equalsimpl0(this.gradient100, secondary.gradient100) && Color.m6105equalsimpl0(this.gradient0, secondary.gradient0);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.gradient100)) * 31) + Color.m6111hashCodeimpl(this.gradient0);
            }

            public String toString() {
                return "Secondary(regular=" + Color.m6112toStringimpl(this.regular) + ", gradient100=" + Color.m6112toStringimpl(this.gradient100) + ", gradient0=" + Color.m6112toStringimpl(this.gradient0) + ")";
            }

            private Secondary(long j, long j2, long j3) {
                this.regular = j;
                this.gradient100 = j2;
                this.gradient0 = j3;
            }

            /* renamed from: getGradient0-0d7_KjU, reason: not valid java name */
            public final long m12632getGradient00d7_KjU() {
                return this.gradient0;
            }

            /* renamed from: getGradient100-0d7_KjU, reason: not valid java name */
            public final long m12633getGradient1000d7_KjU() {
                return this.gradient100;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12634getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Tertiary;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "gradient100", "gradient0", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getGradient100-0d7_KjU", "getGradient0-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Tertiary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Tertiary {
            public static final int $stable = 0;
            private final long gradient0;
            private final long gradient100;
            private final long regular;

            public /* synthetic */ Tertiary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Tertiary m12639copyysEtTa8$default(Tertiary tertiary, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = tertiary.regular;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = tertiary.gradient100;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = tertiary.gradient0;
                }
                return tertiary.m12643copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient100() {
                return this.gradient100;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient0() {
                return this.gradient0;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Tertiary m12643copyysEtTa8(long regular, long gradient100, long gradient0) {
                return new Tertiary(regular, gradient100, gradient0, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Tertiary)) {
                    return false;
                }
                Tertiary tertiary = (Tertiary) other;
                return Color.m6105equalsimpl0(this.regular, tertiary.regular) && Color.m6105equalsimpl0(this.gradient100, tertiary.gradient100) && Color.m6105equalsimpl0(this.gradient0, tertiary.gradient0);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.gradient100)) * 31) + Color.m6111hashCodeimpl(this.gradient0);
            }

            public String toString() {
                return "Tertiary(regular=" + Color.m6112toStringimpl(this.regular) + ", gradient100=" + Color.m6112toStringimpl(this.gradient100) + ", gradient0=" + Color.m6112toStringimpl(this.gradient0) + ")";
            }

            private Tertiary(long j, long j2, long j3) {
                this.regular = j;
                this.gradient100 = j2;
                this.gradient0 = j3;
            }

            /* renamed from: getGradient0-0d7_KjU, reason: not valid java name */
            public final long m12644getGradient00d7_KjU() {
                return this.gradient0;
            }

            /* renamed from: getGradient100-0d7_KjU, reason: not valid java name */
            public final long m12645getGradient1000d7_KjU() {
                return this.gradient100;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12646getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Reversed;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "gradient100", "gradient0", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getGradient100-0d7_KjU", "getGradient0-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Reversed;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Reversed {
            public static final int $stable = 0;
            private final long gradient0;
            private final long gradient100;
            private final long regular;

            public /* synthetic */ Reversed(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Reversed m12619copyysEtTa8$default(Reversed reversed, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = reversed.regular;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = reversed.gradient100;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = reversed.gradient0;
                }
                return reversed.m12623copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient100() {
                return this.gradient100;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getGradient0() {
                return this.gradient0;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Reversed m12623copyysEtTa8(long regular, long gradient100, long gradient0) {
                return new Reversed(regular, gradient100, gradient0, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Reversed)) {
                    return false;
                }
                Reversed reversed = (Reversed) other;
                return Color.m6105equalsimpl0(this.regular, reversed.regular) && Color.m6105equalsimpl0(this.gradient100, reversed.gradient100) && Color.m6105equalsimpl0(this.gradient0, reversed.gradient0);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.gradient100)) * 31) + Color.m6111hashCodeimpl(this.gradient0);
            }

            public String toString() {
                return "Reversed(regular=" + Color.m6112toStringimpl(this.regular) + ", gradient100=" + Color.m6112toStringimpl(this.gradient100) + ", gradient0=" + Color.m6112toStringimpl(this.gradient0) + ")";
            }

            private Reversed(long j, long j2, long j3) {
                this.regular = j;
                this.gradient100 = j2;
                this.gradient0 = j3;
            }

            /* renamed from: getGradient0-0d7_KjU, reason: not valid java name */
            public final long m12624getGradient00d7_KjU() {
                return this.gradient0;
            }

            /* renamed from: getGradient100-0d7_KjU, reason: not valid java name */
            public final long m12625getGradient1000d7_KjU() {
                return this.gradient100;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12626getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Surface;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Surface;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Surface {
            public static final int $stable = 0;
            private final long regular;

            public /* synthetic */ Surface(long j, DefaultConstructorMarker defaultConstructorMarker) {
                this(j);
            }

            /* renamed from: copy-8_81llA$default, reason: not valid java name */
            public static /* synthetic */ Surface m12635copy8_81llA$default(Surface surface, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = surface.regular;
                }
                return surface.m12637copy8_81llA(j);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: copy-8_81llA, reason: not valid java name */
            public final Surface m12637copy8_81llA(long regular) {
                return new Surface(regular, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Surface) && Color.m6105equalsimpl0(this.regular, ((Surface) other).regular);
            }

            public int hashCode() {
                return Color.m6111hashCodeimpl(this.regular);
            }

            public String toString() {
                return "Surface(regular=" + Color.m6112toStringimpl(this.regular) + ")";
            }

            private Surface(long j) {
                this.regular = j;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12638getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Overlay;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$Overlay;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Overlay {
            public static final int $stable = 0;
            private final long regular;

            public /* synthetic */ Overlay(long j, DefaultConstructorMarker defaultConstructorMarker) {
                this(j);
            }

            /* renamed from: copy-8_81llA$default, reason: not valid java name */
            public static /* synthetic */ Overlay m12611copy8_81llA$default(Overlay overlay, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = overlay.regular;
                }
                return overlay.m12613copy8_81llA(j);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: copy-8_81llA, reason: not valid java name */
            public final Overlay m12613copy8_81llA(long regular) {
                return new Overlay(regular, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Overlay) && Color.m6105equalsimpl0(this.regular, ((Overlay) other).regular);
            }

            public int hashCode() {
                return Color.m6111hashCodeimpl(this.regular);
            }

            public String toString() {
                return "Overlay(regular=" + Color.m6112toStringimpl(this.regular) + ")";
            }

            private Overlay(long j) {
                this.regular = j;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12614getRegular0d7_KjU() {
                return this.regular;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\n\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$OnOverlay;", "", "regular", "Landroidx/compose/ui/graphics/Color;", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "component1", "component1-0d7_KjU", "copy", "copy-8_81llA", "(J)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Space$OnOverlay;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class OnOverlay {
            public static final int $stable = 0;
            private final long regular;

            public /* synthetic */ OnOverlay(long j, DefaultConstructorMarker defaultConstructorMarker) {
                this(j);
            }

            /* renamed from: copy-8_81llA$default, reason: not valid java name */
            public static /* synthetic */ OnOverlay m12607copy8_81llA$default(OnOverlay onOverlay, long j, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = onOverlay.regular;
                }
                return onOverlay.m12609copy8_81llA(j);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: copy-8_81llA, reason: not valid java name */
            public final OnOverlay m12609copy8_81llA(long regular) {
                return new OnOverlay(regular, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof OnOverlay) && Color.m6105equalsimpl0(this.regular, ((OnOverlay) other).regular);
            }

            public int hashCode() {
                return Color.m6111hashCodeimpl(this.regular);
            }

            public String toString() {
                return "OnOverlay(regular=" + Color.m6112toStringimpl(this.regular) + ")";
            }

            private OnOverlay(long j) {
                this.regular = j;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12610getRegular0d7_KjU() {
                return this.regular;
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent;", "", "token", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token;", "base", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base;", "onToken", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken;)V", "getToken", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token;", "getBase", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base;", "getOnToken", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Token", "Base", "OnToken", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Accent {
        public static final int $stable = 0;
        private final Base base;
        private final OnToken onToken;
        private final Token token;

        public static /* synthetic */ Accent copy$default(Accent accent, Token token, Base base, OnToken onToken, int i, Object obj) {
            if ((i & 1) != 0) {
                token = accent.token;
            }
            if ((i & 2) != 0) {
                base = accent.base;
            }
            if ((i & 4) != 0) {
                onToken = accent.onToken;
            }
            return accent.copy(token, base, onToken);
        }

        /* renamed from: component1, reason: from getter */
        public final Token getToken() {
            return this.token;
        }

        /* renamed from: component2, reason: from getter */
        public final Base getBase() {
            return this.base;
        }

        /* renamed from: component3, reason: from getter */
        public final OnToken getOnToken() {
            return this.onToken;
        }

        public final Accent copy(Token token, Base base, OnToken onToken) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(onToken, "onToken");
            return new Accent(token, base, onToken);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Accent)) {
                return false;
            }
            Accent accent = (Accent) other;
            return Intrinsics.areEqual(this.token, accent.token) && Intrinsics.areEqual(this.base, accent.base) && Intrinsics.areEqual(this.onToken, accent.onToken);
        }

        public int hashCode() {
            return (((this.token.hashCode() * 31) + this.base.hashCode()) * 31) + this.onToken.hashCode();
        }

        public String toString() {
            return "Accent(token=" + this.token + ", base=" + this.base + ", onToken=" + this.onToken + ")";
        }

        public Accent(Token token, Base base, OnToken onToken) {
            Intrinsics.checkNotNullParameter(token, "token");
            Intrinsics.checkNotNullParameter(base, "base");
            Intrinsics.checkNotNullParameter(onToken, "onToken");
            this.token = token;
            this.base = base;
            this.onToken = onToken;
        }

        public final Base getBase() {
            return this.base;
        }

        public final OnToken getOnToken() {
            return this.onToken;
        }

        public final Token getToken() {
            return this.token;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token;", "", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Secondary;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Secondary;)V", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Secondary;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Primary", "Secondary", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Token {
            public static final int $stable = 0;
            private final Primary primary;
            private final Secondary secondary;

            public static /* synthetic */ Token copy$default(Token token, Primary primary, Secondary secondary, int i, Object obj) {
                if ((i & 1) != 0) {
                    primary = token.primary;
                }
                if ((i & 2) != 0) {
                    secondary = token.secondary;
                }
                return token.copy(primary, secondary);
            }

            /* renamed from: component1, reason: from getter */
            public final Primary getPrimary() {
                return this.primary;
            }

            /* renamed from: component2, reason: from getter */
            public final Secondary getSecondary() {
                return this.secondary;
            }

            public final Token copy(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                return new Token(primary, secondary);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Token)) {
                    return false;
                }
                Token token = (Token) other;
                return Intrinsics.areEqual(this.primary, token.primary) && Intrinsics.areEqual(this.secondary, token.secondary);
            }

            public int hashCode() {
                return (this.primary.hashCode() * 31) + this.secondary.hashCode();
            }

            public String toString() {
                return "Token(primary=" + this.primary + ", secondary=" + this.secondary + ")";
            }

            public Token(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                this.primary = primary;
                this.secondary = secondary;
            }

            public final Primary getPrimary() {
                return this.primary;
            }

            public final Secondary getSecondary() {
                return this.secondary;
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Primary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Primary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Primary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Primary m12385copyysEtTa8$default(Primary primary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = primary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = primary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = primary.light;
                    }
                    return primary.m12389copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Primary m12389copyysEtTa8(long strong, long regular, long light) {
                    return new Primary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Primary)) {
                        return false;
                    }
                    Primary primary = (Primary) other;
                    return Color.m6105equalsimpl0(this.strong, primary.strong) && Color.m6105equalsimpl0(this.regular, primary.regular) && Color.m6105equalsimpl0(this.light, primary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Primary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Primary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12390getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12391getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12392getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Secondary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Token$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Secondary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Secondary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Secondary m12393copyysEtTa8$default(Secondary secondary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = secondary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = secondary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = secondary.light;
                    }
                    return secondary.m12397copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Secondary m12397copyysEtTa8(long strong, long regular, long light) {
                    return new Secondary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Secondary)) {
                        return false;
                    }
                    Secondary secondary = (Secondary) other;
                    return Color.m6105equalsimpl0(this.strong, secondary.strong) && Color.m6105equalsimpl0(this.regular, secondary.regular) && Color.m6105equalsimpl0(this.light, secondary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Secondary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Secondary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12398getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12399getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12400getStrong0d7_KjU() {
                    return this.strong;
                }
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base;", "", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Secondary;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Secondary;)V", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Secondary;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Primary", "Secondary", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Base {
            public static final int $stable = 0;
            private final Primary primary;
            private final Secondary secondary;

            public static /* synthetic */ Base copy$default(Base base, Primary primary, Secondary secondary, int i, Object obj) {
                if ((i & 1) != 0) {
                    primary = base.primary;
                }
                if ((i & 2) != 0) {
                    secondary = base.secondary;
                }
                return base.copy(primary, secondary);
            }

            /* renamed from: component1, reason: from getter */
            public final Primary getPrimary() {
                return this.primary;
            }

            /* renamed from: component2, reason: from getter */
            public final Secondary getSecondary() {
                return this.secondary;
            }

            public final Base copy(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                return new Base(primary, secondary);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Base)) {
                    return false;
                }
                Base base = (Base) other;
                return Intrinsics.areEqual(this.primary, base.primary) && Intrinsics.areEqual(this.secondary, base.secondary);
            }

            public int hashCode() {
                return (this.primary.hashCode() * 31) + this.secondary.hashCode();
            }

            public String toString() {
                return "Base(primary=" + this.primary + ", secondary=" + this.secondary + ")";
            }

            public Base(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                this.primary = primary;
                this.secondary = secondary;
            }

            public final Primary getPrimary() {
                return this.primary;
            }

            public final Secondary getSecondary() {
                return this.secondary;
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Primary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Primary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Primary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Primary m12353copyysEtTa8$default(Primary primary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = primary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = primary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = primary.light;
                    }
                    return primary.m12357copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Primary m12357copyysEtTa8(long strong, long regular, long light) {
                    return new Primary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Primary)) {
                        return false;
                    }
                    Primary primary = (Primary) other;
                    return Color.m6105equalsimpl0(this.strong, primary.strong) && Color.m6105equalsimpl0(this.regular, primary.regular) && Color.m6105equalsimpl0(this.light, primary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Primary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Primary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12358getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12359getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12360getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Secondary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$Base$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Secondary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Secondary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Secondary m12361copyysEtTa8$default(Secondary secondary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = secondary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = secondary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = secondary.light;
                    }
                    return secondary.m12365copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Secondary m12365copyysEtTa8(long strong, long regular, long light) {
                    return new Secondary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Secondary)) {
                        return false;
                    }
                    Secondary secondary = (Secondary) other;
                    return Color.m6105equalsimpl0(this.strong, secondary.strong) && Color.m6105equalsimpl0(this.regular, secondary.regular) && Color.m6105equalsimpl0(this.light, secondary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Secondary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Secondary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12366getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12367getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12368getStrong0d7_KjU() {
                    return this.strong;
                }
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0017B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken;", "", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Secondary;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Secondary;)V", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Secondary;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Primary", "Secondary", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class OnToken {
            public static final int $stable = 0;
            private final Primary primary;
            private final Secondary secondary;

            public static /* synthetic */ OnToken copy$default(OnToken onToken, Primary primary, Secondary secondary, int i, Object obj) {
                if ((i & 1) != 0) {
                    primary = onToken.primary;
                }
                if ((i & 2) != 0) {
                    secondary = onToken.secondary;
                }
                return onToken.copy(primary, secondary);
            }

            /* renamed from: component1, reason: from getter */
            public final Primary getPrimary() {
                return this.primary;
            }

            /* renamed from: component2, reason: from getter */
            public final Secondary getSecondary() {
                return this.secondary;
            }

            public final OnToken copy(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                return new OnToken(primary, secondary);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnToken)) {
                    return false;
                }
                OnToken onToken = (OnToken) other;
                return Intrinsics.areEqual(this.primary, onToken.primary) && Intrinsics.areEqual(this.secondary, onToken.secondary);
            }

            public int hashCode() {
                return (this.primary.hashCode() * 31) + this.secondary.hashCode();
            }

            public String toString() {
                return "OnToken(primary=" + this.primary + ", secondary=" + this.secondary + ")";
            }

            public OnToken(Primary primary, Secondary secondary) {
                Intrinsics.checkNotNullParameter(primary, "primary");
                Intrinsics.checkNotNullParameter(secondary, "secondary");
                this.primary = primary;
                this.secondary = secondary;
            }

            public final Primary getPrimary() {
                return this.primary;
            }

            public final Secondary getSecondary() {
                return this.secondary;
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Primary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Primary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Primary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Primary m12369copyysEtTa8$default(Primary primary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = primary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = primary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = primary.light;
                    }
                    return primary.m12373copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Primary m12373copyysEtTa8(long strong, long regular, long light) {
                    return new Primary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Primary)) {
                        return false;
                    }
                    Primary primary = (Primary) other;
                    return Color.m6105equalsimpl0(this.strong, primary.strong) && Color.m6105equalsimpl0(this.regular, primary.regular) && Color.m6105equalsimpl0(this.light, primary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Primary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Primary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12374getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12375getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12376getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Secondary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Accent$OnToken$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Secondary {
                public static final int $stable = 0;
                private final long light;
                private final long regular;
                private final long strong;

                public /* synthetic */ Secondary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3);
                }

                /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
                public static /* synthetic */ Secondary m12377copyysEtTa8$default(Secondary secondary, long j, long j2, long j3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = secondary.strong;
                    }
                    long j4 = j;
                    if ((i & 2) != 0) {
                        j2 = secondary.regular;
                    }
                    long j5 = j2;
                    if ((i & 4) != 0) {
                        j3 = secondary.light;
                    }
                    return secondary.m12381copyysEtTa8(j4, j5, j3);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: copy-ysEtTa8, reason: not valid java name */
                public final Secondary m12381copyysEtTa8(long strong, long regular, long light) {
                    return new Secondary(strong, regular, light, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Secondary)) {
                        return false;
                    }
                    Secondary secondary = (Secondary) other;
                    return Color.m6105equalsimpl0(this.strong, secondary.strong) && Color.m6105equalsimpl0(this.regular, secondary.regular) && Color.m6105equalsimpl0(this.light, secondary.light);
                }

                public int hashCode() {
                    return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
                }

                public String toString() {
                    return "Secondary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
                }

                private Secondary(long j, long j2, long j3) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12382getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12383getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12384getStrong0d7_KjU() {
                    return this.strong;
                }
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004 !\"#B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface;", "", "shadow", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Shadow;", "neutral", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Neutral;", io.sentry.protocol.Feedback.TYPE, "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback;", "onFeedback", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$OnFeedback;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Shadow;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Neutral;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$OnFeedback;)V", "getShadow", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Shadow;", "getNeutral", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Neutral;", "getFeedback", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback;", "getOnFeedback", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$OnFeedback;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Shadow", "Neutral", "Feedback", "OnFeedback", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Interface {
        public static final int $stable = 0;
        private final Feedback feedback;
        private final Neutral neutral;
        private final OnFeedback onFeedback;
        private final Shadow shadow;

        public static /* synthetic */ Interface copy$default(Interface r0, Shadow shadow, Neutral neutral, Feedback feedback, OnFeedback onFeedback, int i, Object obj) {
            if ((i & 1) != 0) {
                shadow = r0.shadow;
            }
            if ((i & 2) != 0) {
                neutral = r0.neutral;
            }
            if ((i & 4) != 0) {
                feedback = r0.feedback;
            }
            if ((i & 8) != 0) {
                onFeedback = r0.onFeedback;
            }
            return r0.copy(shadow, neutral, feedback, onFeedback);
        }

        /* renamed from: component1, reason: from getter */
        public final Shadow getShadow() {
            return this.shadow;
        }

        /* renamed from: component2, reason: from getter */
        public final Neutral getNeutral() {
            return this.neutral;
        }

        /* renamed from: component3, reason: from getter */
        public final Feedback getFeedback() {
            return this.feedback;
        }

        /* renamed from: component4, reason: from getter */
        public final OnFeedback getOnFeedback() {
            return this.onFeedback;
        }

        public final Interface copy(Shadow shadow, Neutral neutral, Feedback feedback, OnFeedback onFeedback) {
            Intrinsics.checkNotNullParameter(shadow, "shadow");
            Intrinsics.checkNotNullParameter(neutral, "neutral");
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(onFeedback, "onFeedback");
            return new Interface(shadow, neutral, feedback, onFeedback);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Interface)) {
                return false;
            }
            Interface r5 = (Interface) other;
            return Intrinsics.areEqual(this.shadow, r5.shadow) && Intrinsics.areEqual(this.neutral, r5.neutral) && Intrinsics.areEqual(this.feedback, r5.feedback) && Intrinsics.areEqual(this.onFeedback, r5.onFeedback);
        }

        public int hashCode() {
            return (((((this.shadow.hashCode() * 31) + this.neutral.hashCode()) * 31) + this.feedback.hashCode()) * 31) + this.onFeedback.hashCode();
        }

        public String toString() {
            return "Interface(shadow=" + this.shadow + ", neutral=" + this.neutral + ", feedback=" + this.feedback + ", onFeedback=" + this.onFeedback + ")";
        }

        public Interface(Shadow shadow, Neutral neutral, Feedback feedback, OnFeedback onFeedback) {
            Intrinsics.checkNotNullParameter(shadow, "shadow");
            Intrinsics.checkNotNullParameter(neutral, "neutral");
            Intrinsics.checkNotNullParameter(feedback, "feedback");
            Intrinsics.checkNotNullParameter(onFeedback, "onFeedback");
            this.shadow = shadow;
            this.neutral = neutral;
            this.feedback = feedback;
            this.onFeedback = onFeedback;
        }

        public final Feedback getFeedback() {
            return this.feedback;
        }

        public final Neutral getNeutral() {
            return this.neutral;
        }

        public final OnFeedback getOnFeedback() {
            return this.onFeedback;
        }

        public final Shadow getShadow() {
            return this.shadow;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Shadow;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Shadow;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Shadow {
            public static final int $stable = 0;
            private final long light;
            private final long regular;
            private final long strong;

            public /* synthetic */ Shadow(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Shadow m12599copyysEtTa8$default(Shadow shadow, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = shadow.strong;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = shadow.regular;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = shadow.light;
                }
                return shadow.m12603copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Shadow m12603copyysEtTa8(long strong, long regular, long light) {
                return new Shadow(strong, regular, light, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Shadow)) {
                    return false;
                }
                Shadow shadow = (Shadow) other;
                return Color.m6105equalsimpl0(this.strong, shadow.strong) && Color.m6105equalsimpl0(this.regular, shadow.regular) && Color.m6105equalsimpl0(this.light, shadow.light);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
            }

            public String toString() {
                return "Shadow(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
            }

            private Shadow(long j, long j2, long j3) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12604getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12605getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12606getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Neutral;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Neutral;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Neutral {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ Neutral(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Neutral m12579copyjRlVdoo$default(Neutral neutral, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = neutral.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = neutral.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = neutral.light;
                }
                return neutral.m12584copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? neutral.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Neutral m12584copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new Neutral(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Neutral)) {
                    return false;
                }
                Neutral neutral = (Neutral) other;
                return Color.m6105equalsimpl0(this.strong, neutral.strong) && Color.m6105equalsimpl0(this.regular, neutral.regular) && Color.m6105equalsimpl0(this.light, neutral.light) && Color.m6105equalsimpl0(this.lightest, neutral.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "Neutral(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private Neutral(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12585getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12586getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12587getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12588getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0005%&'()B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback;", "", "negative", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Negative;", "positive", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Positive;", "warning", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Warning;", "info", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Info;", "tip", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Tip;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Negative;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Positive;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Warning;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Info;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Tip;)V", "getNegative", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Negative;", "getPositive", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Positive;", "getWarning", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Warning;", "getInfo", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Info;", "getTip", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Tip;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Negative", "Positive", HttpHeaders.WARNING, "Info", "Tip", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Feedback {
            public static final int $stable = 0;
            private final Info info;
            private final Negative negative;
            private final Positive positive;
            private final Tip tip;
            private final Warning warning;

            public static /* synthetic */ Feedback copy$default(Feedback feedback, Negative negative, Positive positive, Warning warning, Info info, Tip tip, int i, Object obj) {
                if ((i & 1) != 0) {
                    negative = feedback.negative;
                }
                if ((i & 2) != 0) {
                    positive = feedback.positive;
                }
                if ((i & 4) != 0) {
                    warning = feedback.warning;
                }
                if ((i & 8) != 0) {
                    info = feedback.info;
                }
                if ((i & 16) != 0) {
                    tip = feedback.tip;
                }
                Tip tip2 = tip;
                Warning warning2 = warning;
                return feedback.copy(negative, positive, warning2, info, tip2);
            }

            /* renamed from: component1, reason: from getter */
            public final Negative getNegative() {
                return this.negative;
            }

            /* renamed from: component2, reason: from getter */
            public final Positive getPositive() {
                return this.positive;
            }

            /* renamed from: component3, reason: from getter */
            public final Warning getWarning() {
                return this.warning;
            }

            /* renamed from: component4, reason: from getter */
            public final Info getInfo() {
                return this.info;
            }

            /* renamed from: component5, reason: from getter */
            public final Tip getTip() {
                return this.tip;
            }

            public final Feedback copy(Negative negative, Positive positive, Warning warning, Info info, Tip tip) {
                Intrinsics.checkNotNullParameter(negative, "negative");
                Intrinsics.checkNotNullParameter(positive, "positive");
                Intrinsics.checkNotNullParameter(warning, "warning");
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(tip, "tip");
                return new Feedback(negative, positive, warning, info, tip);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Feedback)) {
                    return false;
                }
                Feedback feedback = (Feedback) other;
                return Intrinsics.areEqual(this.negative, feedback.negative) && Intrinsics.areEqual(this.positive, feedback.positive) && Intrinsics.areEqual(this.warning, feedback.warning) && Intrinsics.areEqual(this.info, feedback.info) && Intrinsics.areEqual(this.tip, feedback.tip);
            }

            public int hashCode() {
                return (((((((this.negative.hashCode() * 31) + this.positive.hashCode()) * 31) + this.warning.hashCode()) * 31) + this.info.hashCode()) * 31) + this.tip.hashCode();
            }

            public String toString() {
                return "Feedback(negative=" + this.negative + ", positive=" + this.positive + ", warning=" + this.warning + ", info=" + this.info + ", tip=" + this.tip + ")";
            }

            public Feedback(Negative negative, Positive positive, Warning warning, Info info, Tip tip) {
                Intrinsics.checkNotNullParameter(negative, "negative");
                Intrinsics.checkNotNullParameter(positive, "positive");
                Intrinsics.checkNotNullParameter(warning, "warning");
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(tip, "tip");
                this.negative = negative;
                this.positive = positive;
                this.warning = warning;
                this.info = info;
                this.tip = tip;
            }

            public final Info getInfo() {
                return this.info;
            }

            public final Negative getNegative() {
                return this.negative;
            }

            public final Positive getPositive() {
                return this.positive;
            }

            public final Tip getTip() {
                return this.tip;
            }

            public final Warning getWarning() {
                return this.warning;
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Negative;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Negative;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Negative {
                public static final int $stable = 0;
                private final long light;
                private final long lightest;
                private final long regular;
                private final long strong;

                public /* synthetic */ Negative(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3, j4);
                }

                /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
                public static /* synthetic */ Negative m12539copyjRlVdoo$default(Negative negative, long j, long j2, long j3, long j4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = negative.strong;
                    }
                    long j5 = j;
                    if ((i & 2) != 0) {
                        j2 = negative.regular;
                    }
                    long j6 = j2;
                    if ((i & 4) != 0) {
                        j3 = negative.light;
                    }
                    return negative.m12544copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? negative.lightest : j4);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
                public final long getLightest() {
                    return this.lightest;
                }

                /* renamed from: copy-jRlVdoo, reason: not valid java name */
                public final Negative m12544copyjRlVdoo(long strong, long regular, long light, long lightest) {
                    return new Negative(strong, regular, light, lightest, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Negative)) {
                        return false;
                    }
                    Negative negative = (Negative) other;
                    return Color.m6105equalsimpl0(this.strong, negative.strong) && Color.m6105equalsimpl0(this.regular, negative.regular) && Color.m6105equalsimpl0(this.light, negative.light) && Color.m6105equalsimpl0(this.lightest, negative.lightest);
                }

                public int hashCode() {
                    return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
                }

                public String toString() {
                    return "Negative(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
                }

                private Negative(long j, long j2, long j3, long j4) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                    this.lightest = j4;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12545getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
                public final long m12546getLightest0d7_KjU() {
                    return this.lightest;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12547getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12548getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Positive;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Positive;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Positive {
                public static final int $stable = 0;
                private final long light;
                private final long lightest;
                private final long regular;
                private final long strong;

                public /* synthetic */ Positive(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3, j4);
                }

                /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
                public static /* synthetic */ Positive m12549copyjRlVdoo$default(Positive positive, long j, long j2, long j3, long j4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = positive.strong;
                    }
                    long j5 = j;
                    if ((i & 2) != 0) {
                        j2 = positive.regular;
                    }
                    long j6 = j2;
                    if ((i & 4) != 0) {
                        j3 = positive.light;
                    }
                    return positive.m12554copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? positive.lightest : j4);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
                public final long getLightest() {
                    return this.lightest;
                }

                /* renamed from: copy-jRlVdoo, reason: not valid java name */
                public final Positive m12554copyjRlVdoo(long strong, long regular, long light, long lightest) {
                    return new Positive(strong, regular, light, lightest, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Positive)) {
                        return false;
                    }
                    Positive positive = (Positive) other;
                    return Color.m6105equalsimpl0(this.strong, positive.strong) && Color.m6105equalsimpl0(this.regular, positive.regular) && Color.m6105equalsimpl0(this.light, positive.light) && Color.m6105equalsimpl0(this.lightest, positive.lightest);
                }

                public int hashCode() {
                    return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
                }

                public String toString() {
                    return "Positive(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
                }

                private Positive(long j, long j2, long j3, long j4) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                    this.lightest = j4;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12555getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
                public final long m12556getLightest0d7_KjU() {
                    return this.lightest;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12557getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12558getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Warning;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Warning;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Warning {
                public static final int $stable = 0;
                private final long light;
                private final long lightest;
                private final long regular;
                private final long strong;

                public /* synthetic */ Warning(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3, j4);
                }

                /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
                public static /* synthetic */ Warning m12569copyjRlVdoo$default(Warning warning, long j, long j2, long j3, long j4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = warning.strong;
                    }
                    long j5 = j;
                    if ((i & 2) != 0) {
                        j2 = warning.regular;
                    }
                    long j6 = j2;
                    if ((i & 4) != 0) {
                        j3 = warning.light;
                    }
                    return warning.m12574copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? warning.lightest : j4);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
                public final long getLightest() {
                    return this.lightest;
                }

                /* renamed from: copy-jRlVdoo, reason: not valid java name */
                public final Warning m12574copyjRlVdoo(long strong, long regular, long light, long lightest) {
                    return new Warning(strong, regular, light, lightest, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Warning)) {
                        return false;
                    }
                    Warning warning = (Warning) other;
                    return Color.m6105equalsimpl0(this.strong, warning.strong) && Color.m6105equalsimpl0(this.regular, warning.regular) && Color.m6105equalsimpl0(this.light, warning.light) && Color.m6105equalsimpl0(this.lightest, warning.lightest);
                }

                public int hashCode() {
                    return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
                }

                public String toString() {
                    return "Warning(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
                }

                private Warning(long j, long j2, long j3, long j4) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                    this.lightest = j4;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12575getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
                public final long m12576getLightest0d7_KjU() {
                    return this.lightest;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12577getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12578getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Info;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Info;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Info {
                public static final int $stable = 0;
                private final long light;
                private final long lightest;
                private final long regular;
                private final long strong;

                public /* synthetic */ Info(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3, j4);
                }

                /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
                public static /* synthetic */ Info m12529copyjRlVdoo$default(Info info, long j, long j2, long j3, long j4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = info.strong;
                    }
                    long j5 = j;
                    if ((i & 2) != 0) {
                        j2 = info.regular;
                    }
                    long j6 = j2;
                    if ((i & 4) != 0) {
                        j3 = info.light;
                    }
                    return info.m12534copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? info.lightest : j4);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
                public final long getLightest() {
                    return this.lightest;
                }

                /* renamed from: copy-jRlVdoo, reason: not valid java name */
                public final Info m12534copyjRlVdoo(long strong, long regular, long light, long lightest) {
                    return new Info(strong, regular, light, lightest, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Info)) {
                        return false;
                    }
                    Info info = (Info) other;
                    return Color.m6105equalsimpl0(this.strong, info.strong) && Color.m6105equalsimpl0(this.regular, info.regular) && Color.m6105equalsimpl0(this.light, info.light) && Color.m6105equalsimpl0(this.lightest, info.lightest);
                }

                public int hashCode() {
                    return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
                }

                public String toString() {
                    return "Info(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
                }

                private Info(long j, long j2, long j3, long j4) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                    this.lightest = j4;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12535getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
                public final long m12536getLightest0d7_KjU() {
                    return this.lightest;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12537getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12538getStrong0d7_KjU() {
                    return this.strong;
                }
            }

            /* compiled from: MoneyfarmColors.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Tip;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$Feedback$Tip;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes9.dex */
            public static final /* data */ class Tip {
                public static final int $stable = 0;
                private final long light;
                private final long lightest;
                private final long regular;
                private final long strong;

                public /* synthetic */ Tip(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                    this(j, j2, j3, j4);
                }

                /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
                public static /* synthetic */ Tip m12559copyjRlVdoo$default(Tip tip, long j, long j2, long j3, long j4, int i, Object obj) {
                    if ((i & 1) != 0) {
                        j = tip.strong;
                    }
                    long j5 = j;
                    if ((i & 2) != 0) {
                        j2 = tip.regular;
                    }
                    long j6 = j2;
                    if ((i & 4) != 0) {
                        j3 = tip.light;
                    }
                    return tip.m12564copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? tip.lightest : j4);
                }

                /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
                public final long getStrong() {
                    return this.strong;
                }

                /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
                public final long getRegular() {
                    return this.regular;
                }

                /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
                public final long getLight() {
                    return this.light;
                }

                /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
                public final long getLightest() {
                    return this.lightest;
                }

                /* renamed from: copy-jRlVdoo, reason: not valid java name */
                public final Tip m12564copyjRlVdoo(long strong, long regular, long light, long lightest) {
                    return new Tip(strong, regular, light, lightest, null);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof Tip)) {
                        return false;
                    }
                    Tip tip = (Tip) other;
                    return Color.m6105equalsimpl0(this.strong, tip.strong) && Color.m6105equalsimpl0(this.regular, tip.regular) && Color.m6105equalsimpl0(this.light, tip.light) && Color.m6105equalsimpl0(this.lightest, tip.lightest);
                }

                public int hashCode() {
                    return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
                }

                public String toString() {
                    return "Tip(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
                }

                private Tip(long j, long j2, long j3, long j4) {
                    this.strong = j;
                    this.regular = j2;
                    this.light = j3;
                    this.lightest = j4;
                }

                /* renamed from: getLight-0d7_KjU, reason: not valid java name */
                public final long m12565getLight0d7_KjU() {
                    return this.light;
                }

                /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
                public final long m12566getLightest0d7_KjU() {
                    return this.lightest;
                }

                /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
                public final long m12567getRegular0d7_KjU() {
                    return this.regular;
                }

                /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
                public final long m12568getStrong0d7_KjU() {
                    return this.strong;
                }
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$OnFeedback;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Interface$OnFeedback;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class OnFeedback {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ OnFeedback(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ OnFeedback m12589copyjRlVdoo$default(OnFeedback onFeedback, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = onFeedback.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = onFeedback.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = onFeedback.light;
                }
                return onFeedback.m12594copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? onFeedback.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final OnFeedback m12594copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new OnFeedback(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof OnFeedback)) {
                    return false;
                }
                OnFeedback onFeedback = (OnFeedback) other;
                return Color.m6105equalsimpl0(this.strong, onFeedback.strong) && Color.m6105equalsimpl0(this.regular, onFeedback.regular) && Color.m6105equalsimpl0(this.light, onFeedback.light) && Color.m6105equalsimpl0(this.lightest, onFeedback.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "OnFeedback(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private OnFeedback(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12595getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12596getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12597getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12598getStrong0d7_KjU() {
                return this.strong;
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001:\u0005%&'()B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\u000bHÆ\u0003J;\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006*"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature;", "", InvestmentStyleKt.ESG_KEY, "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Esg;", InvestmentStyleKt.THEMATIC_KEY, "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Thematic;", InvestmentStyleKt.CASH_KEY, "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Cash;", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Secondary;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Esg;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Thematic;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Cash;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Secondary;)V", "getEsg", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Esg;", "getThematic", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Thematic;", "getCash", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Cash;", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Secondary;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Esg", "Thematic", "Cash", "Primary", "Secondary", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Feature {
        public static final int $stable = 0;
        private final Cash cash;
        private final Esg esg;
        private final Primary primary;
        private final Secondary secondary;
        private final Thematic thematic;

        public static /* synthetic */ Feature copy$default(Feature feature, Esg esg, Thematic thematic, Cash cash, Primary primary, Secondary secondary, int i, Object obj) {
            if ((i & 1) != 0) {
                esg = feature.esg;
            }
            if ((i & 2) != 0) {
                thematic = feature.thematic;
            }
            if ((i & 4) != 0) {
                cash = feature.cash;
            }
            if ((i & 8) != 0) {
                primary = feature.primary;
            }
            if ((i & 16) != 0) {
                secondary = feature.secondary;
            }
            Secondary secondary2 = secondary;
            Cash cash2 = cash;
            return feature.copy(esg, thematic, cash2, primary, secondary2);
        }

        /* renamed from: component1, reason: from getter */
        public final Esg getEsg() {
            return this.esg;
        }

        /* renamed from: component2, reason: from getter */
        public final Thematic getThematic() {
            return this.thematic;
        }

        /* renamed from: component3, reason: from getter */
        public final Cash getCash() {
            return this.cash;
        }

        /* renamed from: component4, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: component5, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        public final Feature copy(Esg esg, Thematic thematic, Cash cash, Primary primary, Secondary secondary) {
            Intrinsics.checkNotNullParameter(esg, "esg");
            Intrinsics.checkNotNullParameter(thematic, "thematic");
            Intrinsics.checkNotNullParameter(cash, "cash");
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            return new Feature(esg, thematic, cash, primary, secondary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.areEqual(this.esg, feature.esg) && Intrinsics.areEqual(this.thematic, feature.thematic) && Intrinsics.areEqual(this.cash, feature.cash) && Intrinsics.areEqual(this.primary, feature.primary) && Intrinsics.areEqual(this.secondary, feature.secondary);
        }

        public int hashCode() {
            return (((((((this.esg.hashCode() * 31) + this.thematic.hashCode()) * 31) + this.cash.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.secondary.hashCode();
        }

        public String toString() {
            return "Feature(esg=" + this.esg + ", thematic=" + this.thematic + ", cash=" + this.cash + ", primary=" + this.primary + ", secondary=" + this.secondary + ")";
        }

        public Feature(Esg esg, Thematic thematic, Cash cash, Primary primary, Secondary secondary) {
            Intrinsics.checkNotNullParameter(esg, "esg");
            Intrinsics.checkNotNullParameter(thematic, "thematic");
            Intrinsics.checkNotNullParameter(cash, "cash");
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            this.esg = esg;
            this.thematic = thematic;
            this.cash = cash;
            this.primary = primary;
            this.secondary = secondary;
        }

        public final Cash getCash() {
            return this.cash;
        }

        public final Esg getEsg() {
            return this.esg;
        }

        public final Primary getPrimary() {
            return this.primary;
        }

        public final Secondary getSecondary() {
            return this.secondary;
        }

        public final Thematic getThematic() {
            return this.thematic;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Esg;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Esg;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Esg {
            public static final int $stable = 0;
            private final long light;
            private final long regular;
            private final long strong;

            public /* synthetic */ Esg(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Esg m12491copyysEtTa8$default(Esg esg, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = esg.strong;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = esg.regular;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = esg.light;
                }
                return esg.m12495copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Esg m12495copyysEtTa8(long strong, long regular, long light) {
                return new Esg(strong, regular, light, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Esg)) {
                    return false;
                }
                Esg esg = (Esg) other;
                return Color.m6105equalsimpl0(this.strong, esg.strong) && Color.m6105equalsimpl0(this.regular, esg.regular) && Color.m6105equalsimpl0(this.light, esg.light);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light);
            }

            public String toString() {
                return "Esg(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ")";
            }

            private Esg(long j, long j2, long j3) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12496getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12497getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12498getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Thematic;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Thematic;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Thematic {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ Thematic(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Thematic m12519copyjRlVdoo$default(Thematic thematic, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = thematic.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = thematic.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = thematic.light;
                }
                return thematic.m12524copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? thematic.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Thematic m12524copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new Thematic(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Thematic)) {
                    return false;
                }
                Thematic thematic = (Thematic) other;
                return Color.m6105equalsimpl0(this.strong, thematic.strong) && Color.m6105equalsimpl0(this.regular, thematic.regular) && Color.m6105equalsimpl0(this.light, thematic.light) && Color.m6105equalsimpl0(this.lightest, thematic.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "Thematic(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private Thematic(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12525getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12526getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12527getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12528getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Cash;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Cash;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Cash {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ Cash(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Cash m12481copyjRlVdoo$default(Cash cash, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = cash.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = cash.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = cash.light;
                }
                return cash.m12486copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? cash.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Cash m12486copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new Cash(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Cash)) {
                    return false;
                }
                Cash cash = (Cash) other;
                return Color.m6105equalsimpl0(this.strong, cash.strong) && Color.m6105equalsimpl0(this.regular, cash.regular) && Color.m6105equalsimpl0(this.light, cash.light) && Color.m6105equalsimpl0(this.lightest, cash.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "Cash(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private Cash(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12487getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12488getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12489getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12490getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Primary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Primary {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ Primary(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Primary m12499copyjRlVdoo$default(Primary primary, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = primary.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = primary.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = primary.light;
                }
                return primary.m12504copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? primary.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Primary m12504copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new Primary(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Primary)) {
                    return false;
                }
                Primary primary = (Primary) other;
                return Color.m6105equalsimpl0(this.strong, primary.strong) && Color.m6105equalsimpl0(this.regular, primary.regular) && Color.m6105equalsimpl0(this.light, primary.light) && Color.m6105equalsimpl0(this.lightest, primary.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "Primary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private Primary(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12505getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12506getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12507getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12508getStrong0d7_KjU() {
                return this.strong;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Secondary;", "", "strong", "Landroidx/compose/ui/graphics/Color;", "regular", OnfidoAnimWebView.THEME_LIGHT, "lightest", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getStrong-0d7_KjU", "()J", "J", "getRegular-0d7_KjU", "getLight-0d7_KjU", "getLightest-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Feature$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Secondary {
            public static final int $stable = 0;
            private final long light;
            private final long lightest;
            private final long regular;
            private final long strong;

            public /* synthetic */ Secondary(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Secondary m12509copyjRlVdoo$default(Secondary secondary, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = secondary.strong;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = secondary.regular;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = secondary.light;
                }
                return secondary.m12514copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? secondary.lightest : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getStrong() {
                return this.strong;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getLightest() {
                return this.lightest;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Secondary m12514copyjRlVdoo(long strong, long regular, long light, long lightest) {
                return new Secondary(strong, regular, light, lightest, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secondary)) {
                    return false;
                }
                Secondary secondary = (Secondary) other;
                return Color.m6105equalsimpl0(this.strong, secondary.strong) && Color.m6105equalsimpl0(this.regular, secondary.regular) && Color.m6105equalsimpl0(this.light, secondary.light) && Color.m6105equalsimpl0(this.lightest, secondary.lightest);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.strong) * 31) + Color.m6111hashCodeimpl(this.regular)) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lightest);
            }

            public String toString() {
                return "Secondary(strong=" + Color.m6112toStringimpl(this.strong) + ", regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lightest=" + Color.m6112toStringimpl(this.lightest) + ")";
            }

            private Secondary(long j, long j2, long j3, long j4) {
                this.strong = j;
                this.regular = j2;
                this.light = j3;
                this.lightest = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12515getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLightest-0d7_KjU, reason: not valid java name */
            public final long m12516getLightest0d7_KjU() {
                return this.lightest;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12517getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getStrong-0d7_KjU, reason: not valid java name */
            public final long m12518getStrong0d7_KjU() {
                return this.strong;
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0004 !\"#B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\tHÆ\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006$"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart;", "", "primary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Primary;", "secondary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Secondary;", "tertiary", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Tertiary;", "stacked", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Stacked;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Primary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Secondary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Tertiary;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Stacked;)V", "getPrimary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Primary;", "getSecondary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Secondary;", "getTertiary", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Tertiary;", "getStacked", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Stacked;", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Primary", "Secondary", "Tertiary", "Stacked", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Chart {
        public static final int $stable = 0;
        private final Primary primary;
        private final Secondary secondary;
        private final Stacked stacked;
        private final Tertiary tertiary;

        public static /* synthetic */ Chart copy$default(Chart chart, Primary primary, Secondary secondary, Tertiary tertiary, Stacked stacked, int i, Object obj) {
            if ((i & 1) != 0) {
                primary = chart.primary;
            }
            if ((i & 2) != 0) {
                secondary = chart.secondary;
            }
            if ((i & 4) != 0) {
                tertiary = chart.tertiary;
            }
            if ((i & 8) != 0) {
                stacked = chart.stacked;
            }
            return chart.copy(primary, secondary, tertiary, stacked);
        }

        /* renamed from: component1, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        /* renamed from: component2, reason: from getter */
        public final Secondary getSecondary() {
            return this.secondary;
        }

        /* renamed from: component3, reason: from getter */
        public final Tertiary getTertiary() {
            return this.tertiary;
        }

        /* renamed from: component4, reason: from getter */
        public final Stacked getStacked() {
            return this.stacked;
        }

        public final Chart copy(Primary primary, Secondary secondary, Tertiary tertiary, Stacked stacked) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            Intrinsics.checkNotNullParameter(tertiary, "tertiary");
            Intrinsics.checkNotNullParameter(stacked, "stacked");
            return new Chart(primary, secondary, tertiary, stacked);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Chart)) {
                return false;
            }
            Chart chart = (Chart) other;
            return Intrinsics.areEqual(this.primary, chart.primary) && Intrinsics.areEqual(this.secondary, chart.secondary) && Intrinsics.areEqual(this.tertiary, chart.tertiary) && Intrinsics.areEqual(this.stacked, chart.stacked);
        }

        public int hashCode() {
            return (((((this.primary.hashCode() * 31) + this.secondary.hashCode()) * 31) + this.tertiary.hashCode()) * 31) + this.stacked.hashCode();
        }

        public String toString() {
            return "Chart(primary=" + this.primary + ", secondary=" + this.secondary + ", tertiary=" + this.tertiary + ", stacked=" + this.stacked + ")";
        }

        public Chart(Primary primary, Secondary secondary, Tertiary tertiary, Stacked stacked) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondary, "secondary");
            Intrinsics.checkNotNullParameter(tertiary, "tertiary");
            Intrinsics.checkNotNullParameter(stacked, "stacked");
            this.primary = primary;
            this.secondary = secondary;
            this.tertiary = tertiary;
            this.stacked = stacked;
        }

        public final Primary getPrimary() {
            return this.primary;
        }

        public final Secondary getSecondary() {
            return this.secondary;
        }

        public final Stacked getStacked() {
            return this.stacked;
        }

        public final Tertiary getTertiary() {
            return this.tertiary;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Primary;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Primary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Primary {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long main;

            public /* synthetic */ Primary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Primary m12431copyysEtTa8$default(Primary primary, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = primary.main;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = primary.child01;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = primary.child02;
                }
                return primary.m12435copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Primary m12435copyysEtTa8(long main, long child01, long child02) {
                return new Primary(main, child01, child02, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Primary)) {
                    return false;
                }
                Primary primary = (Primary) other;
                return Color.m6105equalsimpl0(this.main, primary.main) && Color.m6105equalsimpl0(this.child01, primary.child01) && Color.m6105equalsimpl0(this.child02, primary.child02);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02);
            }

            public String toString() {
                return "Primary(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ")";
            }

            private Primary(long j, long j2, long j3) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12436getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12437getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12438getMain0d7_KjU() {
                return this.main;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Secondary;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Secondary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Secondary {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long main;

            public /* synthetic */ Secondary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Secondary m12439copyysEtTa8$default(Secondary secondary, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = secondary.main;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = secondary.child01;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = secondary.child02;
                }
                return secondary.m12443copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Secondary m12443copyysEtTa8(long main, long child01, long child02) {
                return new Secondary(main, child01, child02, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Secondary)) {
                    return false;
                }
                Secondary secondary = (Secondary) other;
                return Color.m6105equalsimpl0(this.main, secondary.main) && Color.m6105equalsimpl0(this.child01, secondary.child01) && Color.m6105equalsimpl0(this.child02, secondary.child02);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02);
            }

            public String toString() {
                return "Secondary(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ")";
            }

            private Secondary(long j, long j2, long j3) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12444getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12445getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12446getMain0d7_KjU() {
                return this.main;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Tertiary;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Tertiary;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Tertiary {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long main;

            public /* synthetic */ Tertiary(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Tertiary m12473copyysEtTa8$default(Tertiary tertiary, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = tertiary.main;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = tertiary.child01;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = tertiary.child02;
                }
                return tertiary.m12477copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Tertiary m12477copyysEtTa8(long main, long child01, long child02) {
                return new Tertiary(main, child01, child02, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Tertiary)) {
                    return false;
                }
                Tertiary tertiary = (Tertiary) other;
                return Color.m6105equalsimpl0(this.main, tertiary.main) && Color.m6105equalsimpl0(this.child01, tertiary.child01) && Color.m6105equalsimpl0(this.child02, tertiary.child02);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02);
            }

            public String toString() {
                return "Tertiary(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ")";
            }

            private Tertiary(long j, long j2, long j3) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12478getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12479getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12480getMain0d7_KjU() {
                return this.main;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b7\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u0012J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0012J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u0012J\u0010\u0010)\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u0012J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u0012J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u0012J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010\u0012J\u0010\u00101\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b2\u0010\u0012J\u0010\u00103\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b4\u0010\u0012J\u0010\u00105\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b6\u0010\u0012J\u0088\u0001\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b8\u00109J\u0013\u0010:\u001a\u00020;2\b\u0010<\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010=\u001a\u00020>HÖ\u0001J\t\u0010?\u001a\u00020@HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0016\u0010\u0012R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0017\u0010\u0012R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0018\u0010\u0012R\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0019\u0010\u0012R\u0013\u0010\n\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001a\u0010\u0012R\u0013\u0010\u000b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001b\u0010\u0012R\u0013\u0010\f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001c\u0010\u0012R\u0013\u0010\r\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001d\u0010\u0012R\u0013\u0010\u000e\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001e\u0010\u0012¨\u0006A"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Stacked;", "", "primary", "Landroidx/compose/ui/graphics/Color;", "secondary", "tertiary", "fourth", "fifth", "sixth", "seventh", "eighth", "ninth", "tenth", "eleventh", "twelfth", "<init>", "(JJJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getPrimary-0d7_KjU", "()J", "J", "getSecondary-0d7_KjU", "getTertiary-0d7_KjU", "getFourth-0d7_KjU", "getFifth-0d7_KjU", "getSixth-0d7_KjU", "getSeventh-0d7_KjU", "getEighth-0d7_KjU", "getNinth-0d7_KjU", "getTenth-0d7_KjU", "getEleventh-0d7_KjU", "getTwelfth-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "component11", "component11-0d7_KjU", "component12", "component12-0d7_KjU", "copy", "copy-2qZNXz8", "(JJJJJJJJJJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Chart$Stacked;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Stacked {
            public static final int $stable = 0;
            private final long eighth;
            private final long eleventh;
            private final long fifth;
            private final long fourth;
            private final long ninth;
            private final long primary;
            private final long secondary;
            private final long seventh;
            private final long sixth;
            private final long tenth;
            private final long tertiary;
            private final long twelfth;

            public /* synthetic */ Stacked(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11, j12);
            }

            /* renamed from: copy-2qZNXz8$default, reason: not valid java name */
            public static /* synthetic */ Stacked m12447copy2qZNXz8$default(Stacked stacked, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, int i, Object obj) {
                long j13;
                long j14;
                long j15 = (i & 1) != 0 ? stacked.primary : j;
                long j16 = (i & 2) != 0 ? stacked.secondary : j2;
                long j17 = (i & 4) != 0 ? stacked.tertiary : j3;
                long j18 = (i & 8) != 0 ? stacked.fourth : j4;
                long j19 = (i & 16) != 0 ? stacked.fifth : j5;
                long j20 = (i & 32) != 0 ? stacked.sixth : j6;
                long j21 = (i & 64) != 0 ? stacked.seventh : j7;
                long j22 = j15;
                long j23 = (i & 128) != 0 ? stacked.eighth : j8;
                long j24 = (i & 256) != 0 ? stacked.ninth : j9;
                long j25 = (i & 512) != 0 ? stacked.tenth : j10;
                long j26 = (i & 1024) != 0 ? stacked.eleventh : j11;
                if ((i & 2048) != 0) {
                    j14 = j26;
                    j13 = stacked.twelfth;
                } else {
                    j13 = j12;
                    j14 = j26;
                }
                return stacked.m12460copy2qZNXz8(j22, j16, j17, j18, j19, j20, j21, j23, j24, j25, j14, j13);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getPrimary() {
                return this.primary;
            }

            /* renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
            public final long getTenth() {
                return this.tenth;
            }

            /* renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
            public final long getEleventh() {
                return this.eleventh;
            }

            /* renamed from: component12-0d7_KjU, reason: not valid java name and from getter */
            public final long getTwelfth() {
                return this.twelfth;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getSecondary() {
                return this.secondary;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getTertiary() {
                return this.tertiary;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getFourth() {
                return this.fourth;
            }

            /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
            public final long getFifth() {
                return this.fifth;
            }

            /* renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
            public final long getSixth() {
                return this.sixth;
            }

            /* renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
            public final long getSeventh() {
                return this.seventh;
            }

            /* renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
            public final long getEighth() {
                return this.eighth;
            }

            /* renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
            public final long getNinth() {
                return this.ninth;
            }

            /* renamed from: copy-2qZNXz8, reason: not valid java name */
            public final Stacked m12460copy2qZNXz8(long primary, long secondary, long tertiary, long fourth, long fifth, long sixth, long seventh, long eighth, long ninth, long tenth, long eleventh, long twelfth) {
                return new Stacked(primary, secondary, tertiary, fourth, fifth, sixth, seventh, eighth, ninth, tenth, eleventh, twelfth, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Stacked)) {
                    return false;
                }
                Stacked stacked = (Stacked) other;
                return Color.m6105equalsimpl0(this.primary, stacked.primary) && Color.m6105equalsimpl0(this.secondary, stacked.secondary) && Color.m6105equalsimpl0(this.tertiary, stacked.tertiary) && Color.m6105equalsimpl0(this.fourth, stacked.fourth) && Color.m6105equalsimpl0(this.fifth, stacked.fifth) && Color.m6105equalsimpl0(this.sixth, stacked.sixth) && Color.m6105equalsimpl0(this.seventh, stacked.seventh) && Color.m6105equalsimpl0(this.eighth, stacked.eighth) && Color.m6105equalsimpl0(this.ninth, stacked.ninth) && Color.m6105equalsimpl0(this.tenth, stacked.tenth) && Color.m6105equalsimpl0(this.eleventh, stacked.eleventh) && Color.m6105equalsimpl0(this.twelfth, stacked.twelfth);
            }

            public int hashCode() {
                return (((((((((((((((((((((Color.m6111hashCodeimpl(this.primary) * 31) + Color.m6111hashCodeimpl(this.secondary)) * 31) + Color.m6111hashCodeimpl(this.tertiary)) * 31) + Color.m6111hashCodeimpl(this.fourth)) * 31) + Color.m6111hashCodeimpl(this.fifth)) * 31) + Color.m6111hashCodeimpl(this.sixth)) * 31) + Color.m6111hashCodeimpl(this.seventh)) * 31) + Color.m6111hashCodeimpl(this.eighth)) * 31) + Color.m6111hashCodeimpl(this.ninth)) * 31) + Color.m6111hashCodeimpl(this.tenth)) * 31) + Color.m6111hashCodeimpl(this.eleventh)) * 31) + Color.m6111hashCodeimpl(this.twelfth);
            }

            public String toString() {
                return "Stacked(primary=" + Color.m6112toStringimpl(this.primary) + ", secondary=" + Color.m6112toStringimpl(this.secondary) + ", tertiary=" + Color.m6112toStringimpl(this.tertiary) + ", fourth=" + Color.m6112toStringimpl(this.fourth) + ", fifth=" + Color.m6112toStringimpl(this.fifth) + ", sixth=" + Color.m6112toStringimpl(this.sixth) + ", seventh=" + Color.m6112toStringimpl(this.seventh) + ", eighth=" + Color.m6112toStringimpl(this.eighth) + ", ninth=" + Color.m6112toStringimpl(this.ninth) + ", tenth=" + Color.m6112toStringimpl(this.tenth) + ", eleventh=" + Color.m6112toStringimpl(this.eleventh) + ", twelfth=" + Color.m6112toStringimpl(this.twelfth) + ")";
            }

            private Stacked(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
                this.primary = j;
                this.secondary = j2;
                this.tertiary = j3;
                this.fourth = j4;
                this.fifth = j5;
                this.sixth = j6;
                this.seventh = j7;
                this.eighth = j8;
                this.ninth = j9;
                this.tenth = j10;
                this.eleventh = j11;
                this.twelfth = j12;
            }

            /* renamed from: getPrimary-0d7_KjU, reason: not valid java name */
            public final long m12466getPrimary0d7_KjU() {
                return this.primary;
            }

            /* renamed from: getSecondary-0d7_KjU, reason: not valid java name */
            public final long m12467getSecondary0d7_KjU() {
                return this.secondary;
            }

            /* renamed from: getTertiary-0d7_KjU, reason: not valid java name */
            public final long m12471getTertiary0d7_KjU() {
                return this.tertiary;
            }

            /* renamed from: getFourth-0d7_KjU, reason: not valid java name */
            public final long m12464getFourth0d7_KjU() {
                return this.fourth;
            }

            /* renamed from: getFifth-0d7_KjU, reason: not valid java name */
            public final long m12463getFifth0d7_KjU() {
                return this.fifth;
            }

            /* renamed from: getSixth-0d7_KjU, reason: not valid java name */
            public final long m12469getSixth0d7_KjU() {
                return this.sixth;
            }

            /* renamed from: getSeventh-0d7_KjU, reason: not valid java name */
            public final long m12468getSeventh0d7_KjU() {
                return this.seventh;
            }

            /* renamed from: getEighth-0d7_KjU, reason: not valid java name */
            public final long m12461getEighth0d7_KjU() {
                return this.eighth;
            }

            /* renamed from: getNinth-0d7_KjU, reason: not valid java name */
            public final long m12465getNinth0d7_KjU() {
                return this.ninth;
            }

            /* renamed from: getTenth-0d7_KjU, reason: not valid java name */
            public final long m12470getTenth0d7_KjU() {
                return this.tenth;
            }

            /* renamed from: getEleventh-0d7_KjU, reason: not valid java name */
            public final long m12462getEleventh0d7_KjU() {
                return this.eleventh;
            }

            /* renamed from: getTwelfth-0d7_KjU, reason: not valid java name */
            public final long m12472getTwelfth0d7_KjU() {
                return this.twelfth;
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001b\u001cB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation;", "", "bond", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Bond;", "equity", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Equity;", Request.JsonKeys.OTHER, "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Other;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Bond;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Equity;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Other;)V", "getBond", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Bond;", "getEquity", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Equity;", "getOther", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Other;", "component1", "component2", "component3", "copy", "equals", "", "hashCode", "", "toString", "", "Bond", "Equity", "Other", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Allocation {
        public static final int $stable = 0;
        private final Bond bond;
        private final Equity equity;
        private final Other other;

        public static /* synthetic */ Allocation copy$default(Allocation allocation, Bond bond, Equity equity, Other other, int i, Object obj) {
            if ((i & 1) != 0) {
                bond = allocation.bond;
            }
            if ((i & 2) != 0) {
                equity = allocation.equity;
            }
            if ((i & 4) != 0) {
                other = allocation.other;
            }
            return allocation.copy(bond, equity, other);
        }

        /* renamed from: component1, reason: from getter */
        public final Bond getBond() {
            return this.bond;
        }

        /* renamed from: component2, reason: from getter */
        public final Equity getEquity() {
            return this.equity;
        }

        /* renamed from: component3, reason: from getter */
        public final Other getOther() {
            return this.other;
        }

        public final Allocation copy(Bond bond, Equity equity, Other other) {
            Intrinsics.checkNotNullParameter(bond, "bond");
            Intrinsics.checkNotNullParameter(equity, "equity");
            Intrinsics.checkNotNullParameter(other, "other");
            return new Allocation(bond, equity, other);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Allocation)) {
                return false;
            }
            Allocation allocation = (Allocation) other;
            return Intrinsics.areEqual(this.bond, allocation.bond) && Intrinsics.areEqual(this.equity, allocation.equity) && Intrinsics.areEqual(this.other, allocation.other);
        }

        public int hashCode() {
            return (((this.bond.hashCode() * 31) + this.equity.hashCode()) * 31) + this.other.hashCode();
        }

        public String toString() {
            return "Allocation(bond=" + this.bond + ", equity=" + this.equity + ", other=" + this.other + ")";
        }

        public Allocation(Bond bond, Equity equity, Other other) {
            Intrinsics.checkNotNullParameter(bond, "bond");
            Intrinsics.checkNotNullParameter(equity, "equity");
            Intrinsics.checkNotNullParameter(other, "other");
            this.bond = bond;
            this.equity = equity;
            this.other = other;
        }

        public final Bond getBond() {
            return this.bond;
        }

        public final Equity getEquity() {
            return this.equity;
        }

        public final Other getOther() {
            return this.other;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\fJ\u0010\u0010\u0017\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0018\u0010\fJ\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\fJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001c\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\fJL\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b \u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u0012\u0010\f¨\u0006)"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Bond;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "child03", "child04", "child05", "<init>", "(JJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "getChild03-0d7_KjU", "getChild04-0d7_KjU", "getChild05-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "copy", "copy-tNS2XkQ", "(JJJJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Bond;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Bond {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long child03;
            private final long child04;
            private final long child05;
            private final long main;

            public /* synthetic */ Bond(long j, long j2, long j3, long j4, long j5, long j6, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4, j5, j6);
            }

            /* renamed from: copy-tNS2XkQ$default, reason: not valid java name */
            public static /* synthetic */ Bond m12401copytNS2XkQ$default(Bond bond, long j, long j2, long j3, long j4, long j5, long j6, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = bond.main;
                }
                return bond.m12408copytNS2XkQ(j, (i & 2) != 0 ? bond.child01 : j2, (i & 4) != 0 ? bond.child02 : j3, (i & 8) != 0 ? bond.child03 : j4, (i & 16) != 0 ? bond.child04 : j5, (i & 32) != 0 ? bond.child05 : j6);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild03() {
                return this.child03;
            }

            /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild04() {
                return this.child04;
            }

            /* renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild05() {
                return this.child05;
            }

            /* renamed from: copy-tNS2XkQ, reason: not valid java name */
            public final Bond m12408copytNS2XkQ(long main, long child01, long child02, long child03, long child04, long child05) {
                return new Bond(main, child01, child02, child03, child04, child05, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Bond)) {
                    return false;
                }
                Bond bond = (Bond) other;
                return Color.m6105equalsimpl0(this.main, bond.main) && Color.m6105equalsimpl0(this.child01, bond.child01) && Color.m6105equalsimpl0(this.child02, bond.child02) && Color.m6105equalsimpl0(this.child03, bond.child03) && Color.m6105equalsimpl0(this.child04, bond.child04) && Color.m6105equalsimpl0(this.child05, bond.child05);
            }

            public int hashCode() {
                return (((((((((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02)) * 31) + Color.m6111hashCodeimpl(this.child03)) * 31) + Color.m6111hashCodeimpl(this.child04)) * 31) + Color.m6111hashCodeimpl(this.child05);
            }

            public String toString() {
                return "Bond(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ", child03=" + Color.m6112toStringimpl(this.child03) + ", child04=" + Color.m6112toStringimpl(this.child04) + ", child05=" + Color.m6112toStringimpl(this.child05) + ")";
            }

            private Bond(long j, long j2, long j3, long j4, long j5, long j6) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
                this.child03 = j4;
                this.child04 = j5;
                this.child05 = j6;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12409getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12410getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getChild03-0d7_KjU, reason: not valid java name */
            public final long m12411getChild030d7_KjU() {
                return this.child03;
            }

            /* renamed from: getChild04-0d7_KjU, reason: not valid java name */
            public final long m12412getChild040d7_KjU() {
                return this.child04;
            }

            /* renamed from: getChild05-0d7_KjU, reason: not valid java name */
            public final long m12413getChild050d7_KjU() {
                return this.child05;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12414getMain0d7_KjU() {
                return this.main;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Equity;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Equity;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Equity {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long main;

            public /* synthetic */ Equity(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Equity m12415copyysEtTa8$default(Equity equity, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = equity.main;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = equity.child01;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = equity.child02;
                }
                return equity.m12419copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Equity m12419copyysEtTa8(long main, long child01, long child02) {
                return new Equity(main, child01, child02, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Equity)) {
                    return false;
                }
                Equity equity = (Equity) other;
                return Color.m6105equalsimpl0(this.main, equity.main) && Color.m6105equalsimpl0(this.child01, equity.child01) && Color.m6105equalsimpl0(this.child02, equity.child02);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02);
            }

            public String toString() {
                return "Equity(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ")";
            }

            private Equity(long j, long j2, long j3) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12420getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12421getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12422getMain0d7_KjU() {
                return this.main;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ.\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\f\u0010\t¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Other;", "", "main", "Landroidx/compose/ui/graphics/Color;", "child01", "child02", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMain-0d7_KjU", "()J", "J", "getChild01-0d7_KjU", "getChild02-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "copy", "copy-ysEtTa8", "(JJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Allocation$Other;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Other {
            public static final int $stable = 0;
            private final long child01;
            private final long child02;
            private final long main;

            public /* synthetic */ Other(long j, long j2, long j3, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3);
            }

            /* renamed from: copy-ysEtTa8$default, reason: not valid java name */
            public static /* synthetic */ Other m12423copyysEtTa8$default(Other other, long j, long j2, long j3, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = other.main;
                }
                long j4 = j;
                if ((i & 2) != 0) {
                    j2 = other.child01;
                }
                long j5 = j2;
                if ((i & 4) != 0) {
                    j3 = other.child02;
                }
                return other.m12427copyysEtTa8(j4, j5, j3);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getMain() {
                return this.main;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild01() {
                return this.child01;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getChild02() {
                return this.child02;
            }

            /* renamed from: copy-ysEtTa8, reason: not valid java name */
            public final Other m12427copyysEtTa8(long main, long child01, long child02) {
                return new Other(main, child01, child02, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Other)) {
                    return false;
                }
                Other other2 = (Other) other;
                return Color.m6105equalsimpl0(this.main, other2.main) && Color.m6105equalsimpl0(this.child01, other2.child01) && Color.m6105equalsimpl0(this.child02, other2.child02);
            }

            public int hashCode() {
                return (((Color.m6111hashCodeimpl(this.main) * 31) + Color.m6111hashCodeimpl(this.child01)) * 31) + Color.m6111hashCodeimpl(this.child02);
            }

            public String toString() {
                return "Other(main=" + Color.m6112toStringimpl(this.main) + ", child01=" + Color.m6112toStringimpl(this.child01) + ", child02=" + Color.m6112toStringimpl(this.child02) + ")";
            }

            private Other(long j, long j2, long j3) {
                this.main = j;
                this.child01 = j2;
                this.child02 = j3;
            }

            /* renamed from: getChild01-0d7_KjU, reason: not valid java name */
            public final long m12428getChild010d7_KjU() {
                return this.child01;
            }

            /* renamed from: getChild02-0d7_KjU, reason: not valid java name */
            public final long m12429getChild020d7_KjU() {
                return this.child02;
            }

            /* renamed from: getMain-0d7_KjU, reason: not valid java name */
            public final long m12430getMain0d7_KjU() {
                return this.main;
            }
        }
    }

    /* compiled from: MoneyfarmColors.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001b\u001c\u001dB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text;", "", "title", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Title;", "paragraph", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Paragraph;", "label", "Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Label;", "<init>", "(Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Title;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Paragraph;Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Label;)V", "getTitle", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Title;", "getParagraph", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Paragraph;", "getLabel", "()Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Label;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "Title", "Paragraph", "Label", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* data */ class Text {
        public static final int $stable = 0;
        private final Label label;
        private final Paragraph paragraph;
        private final Title title;

        public static /* synthetic */ Text copy$default(Text text, Title title, Paragraph paragraph, Label label, int i, Object obj) {
            if ((i & 1) != 0) {
                title = text.title;
            }
            if ((i & 2) != 0) {
                paragraph = text.paragraph;
            }
            if ((i & 4) != 0) {
                label = text.label;
            }
            return text.copy(title, paragraph, label);
        }

        /* renamed from: component1, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final Paragraph getParagraph() {
            return this.paragraph;
        }

        /* renamed from: component3, reason: from getter */
        public final Label getLabel() {
            return this.label;
        }

        public final Text copy(Title title, Paragraph paragraph, Label label) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            Intrinsics.checkNotNullParameter(label, "label");
            return new Text(title, paragraph, label);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Text)) {
                return false;
            }
            Text text = (Text) other;
            return Intrinsics.areEqual(this.title, text.title) && Intrinsics.areEqual(this.paragraph, text.paragraph) && Intrinsics.areEqual(this.label, text.label);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.paragraph.hashCode()) * 31) + this.label.hashCode();
        }

        public String toString() {
            return "Text(title=" + this.title + ", paragraph=" + this.paragraph + ", label=" + this.label + ")";
        }

        public Text(Title title, Paragraph paragraph, Label label) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            Intrinsics.checkNotNullParameter(label, "label");
            this.title = title;
            this.paragraph = paragraph;
            this.label = label;
        }

        public final Label getLabel() {
            return this.label;
        }

        public final Paragraph getParagraph() {
            return this.paragraph;
        }

        public final Title getTitle() {
            return this.title;
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Title;", "", "regular", "Landroidx/compose/ui/graphics/Color;", OnfidoAnimWebView.THEME_LIGHT, "lighter", "reversed", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getLight-0d7_KjU", "getLighter-0d7_KjU", "getReversed-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Title;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Title {
            public static final int $stable = 0;
            private final long light;
            private final long lighter;
            private final long regular;
            private final long reversed;

            public /* synthetic */ Title(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Title m12681copyjRlVdoo$default(Title title, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = title.regular;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = title.light;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = title.lighter;
                }
                return title.m12686copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? title.reversed : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLighter() {
                return this.lighter;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getReversed() {
                return this.reversed;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Title m12686copyjRlVdoo(long regular, long light, long lighter, long reversed) {
                return new Title(regular, light, lighter, reversed, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Title)) {
                    return false;
                }
                Title title = (Title) other;
                return Color.m6105equalsimpl0(this.regular, title.regular) && Color.m6105equalsimpl0(this.light, title.light) && Color.m6105equalsimpl0(this.lighter, title.lighter) && Color.m6105equalsimpl0(this.reversed, title.reversed);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lighter)) * 31) + Color.m6111hashCodeimpl(this.reversed);
            }

            public String toString() {
                return "Title(regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lighter=" + Color.m6112toStringimpl(this.lighter) + ", reversed=" + Color.m6112toStringimpl(this.reversed) + ")";
            }

            private Title(long j, long j2, long j3, long j4) {
                this.regular = j;
                this.light = j2;
                this.lighter = j3;
                this.reversed = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12687getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLighter-0d7_KjU, reason: not valid java name */
            public final long m12688getLighter0d7_KjU() {
                return this.lighter;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12689getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getReversed-0d7_KjU, reason: not valid java name */
            public final long m12690getReversed0d7_KjU() {
                return this.reversed;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\nJ\u0010\u0010\u0013\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0015\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0016\u0010\nJ8\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020 HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\r\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\u000e\u0010\n¨\u0006!"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Paragraph;", "", "regular", "Landroidx/compose/ui/graphics/Color;", OnfidoAnimWebView.THEME_LIGHT, "lighter", "reversed", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getLight-0d7_KjU", "getLighter-0d7_KjU", "getReversed-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "copy", "copy-jRlVdoo", "(JJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Paragraph;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Paragraph {
            public static final int $stable = 0;
            private final long light;
            private final long lighter;
            private final long regular;
            private final long reversed;

            public /* synthetic */ Paragraph(long j, long j2, long j3, long j4, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4);
            }

            /* renamed from: copy-jRlVdoo$default, reason: not valid java name */
            public static /* synthetic */ Paragraph m12671copyjRlVdoo$default(Paragraph paragraph, long j, long j2, long j3, long j4, int i, Object obj) {
                if ((i & 1) != 0) {
                    j = paragraph.regular;
                }
                long j5 = j;
                if ((i & 2) != 0) {
                    j2 = paragraph.light;
                }
                long j6 = j2;
                if ((i & 4) != 0) {
                    j3 = paragraph.lighter;
                }
                return paragraph.m12676copyjRlVdoo(j5, j6, j3, (i & 8) != 0 ? paragraph.reversed : j4);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLighter() {
                return this.lighter;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getReversed() {
                return this.reversed;
            }

            /* renamed from: copy-jRlVdoo, reason: not valid java name */
            public final Paragraph m12676copyjRlVdoo(long regular, long light, long lighter, long reversed) {
                return new Paragraph(regular, light, lighter, reversed, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Paragraph)) {
                    return false;
                }
                Paragraph paragraph = (Paragraph) other;
                return Color.m6105equalsimpl0(this.regular, paragraph.regular) && Color.m6105equalsimpl0(this.light, paragraph.light) && Color.m6105equalsimpl0(this.lighter, paragraph.lighter) && Color.m6105equalsimpl0(this.reversed, paragraph.reversed);
            }

            public int hashCode() {
                return (((((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lighter)) * 31) + Color.m6111hashCodeimpl(this.reversed);
            }

            public String toString() {
                return "Paragraph(regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lighter=" + Color.m6112toStringimpl(this.lighter) + ", reversed=" + Color.m6112toStringimpl(this.reversed) + ")";
            }

            private Paragraph(long j, long j2, long j3, long j4) {
                this.regular = j;
                this.light = j2;
                this.lighter = j3;
                this.reversed = j4;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12677getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLighter-0d7_KjU, reason: not valid java name */
            public final long m12678getLighter0d7_KjU() {
                return this.lighter;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12679getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getReversed-0d7_KjU, reason: not valid java name */
            public final long m12680getReversed0d7_KjU() {
                return this.reversed;
            }
        }

        /* compiled from: MoneyfarmColors.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u001d\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0011J\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b \u0010\u0011J\u0010\u0010!\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\"\u0010\u0011J\u0010\u0010#\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b$\u0010\u0011J\u0010\u0010%\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b&\u0010\u0011J\u0010\u0010'\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b(\u0010\u0011J\u0010\u0010)\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010\u0011J\u0010\u0010+\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010\u0011J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010\u0011J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010\u0011J\u0010\u00101\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b2\u0010\u0011J~\u00103\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b4\u00105J\u0013\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020<HÖ\u0001R\u0013\u0010\u0002\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0005\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0006\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\u0007\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\t\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0018\u0010\u0011R\u0013\u0010\n\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0019\u0010\u0011R\u0013\u0010\u000b\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001a\u0010\u0011R\u0013\u0010\f\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\r\u001a\u00020\u0003¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u001c\u0010\u0011¨\u0006="}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Label;", "", "regular", "Landroidx/compose/ui/graphics/Color;", OnfidoAnimWebView.THEME_LIGHT, "lighter", "reversed", "negative", "positive", "warning", "info", "primary", "secondary", "tertiary", "<init>", "(JJJJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getRegular-0d7_KjU", "()J", "J", "getLight-0d7_KjU", "getLighter-0d7_KjU", "getReversed-0d7_KjU", "getNegative-0d7_KjU", "getPositive-0d7_KjU", "getWarning-0d7_KjU", "getInfo-0d7_KjU", "getPrimary-0d7_KjU", "getSecondary-0d7_KjU", "getTertiary-0d7_KjU", "component1", "component1-0d7_KjU", "component2", "component2-0d7_KjU", "component3", "component3-0d7_KjU", "component4", "component4-0d7_KjU", "component5", "component5-0d7_KjU", "component6", "component6-0d7_KjU", "component7", "component7-0d7_KjU", "component8", "component8-0d7_KjU", "component9", "component9-0d7_KjU", "component10", "component10-0d7_KjU", "component11", "component11-0d7_KjU", "copy", "copy-KpyCeHw", "(JJJJJJJJJJJ)Lcom/moneyfarm/ds/theme/MoneyfarmColors$Text$Label;", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final /* data */ class Label {
            public static final int $stable = 0;
            private final long info;
            private final long light;
            private final long lighter;
            private final long negative;
            private final long positive;
            private final long primary;
            private final long regular;
            private final long reversed;
            private final long secondary;
            private final long tertiary;
            private final long warning;

            public /* synthetic */ Label(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, DefaultConstructorMarker defaultConstructorMarker) {
                this(j, j2, j3, j4, j5, j6, j7, j8, j9, j10, j11);
            }

            /* renamed from: copy-KpyCeHw$default, reason: not valid java name */
            public static /* synthetic */ Label m12647copyKpyCeHw$default(Label label, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, int i, Object obj) {
                long j12;
                long j13;
                long j14 = (i & 1) != 0 ? label.regular : j;
                long j15 = (i & 2) != 0 ? label.light : j2;
                long j16 = (i & 4) != 0 ? label.lighter : j3;
                long j17 = (i & 8) != 0 ? label.reversed : j4;
                long j18 = (i & 16) != 0 ? label.negative : j5;
                long j19 = (i & 32) != 0 ? label.positive : j6;
                long j20 = (i & 64) != 0 ? label.warning : j7;
                long j21 = j14;
                long j22 = (i & 128) != 0 ? label.info : j8;
                long j23 = (i & 256) != 0 ? label.primary : j9;
                long j24 = (i & 512) != 0 ? label.secondary : j10;
                if ((i & 1024) != 0) {
                    j13 = j24;
                    j12 = label.tertiary;
                } else {
                    j12 = j11;
                    j13 = j24;
                }
                return label.m12659copyKpyCeHw(j21, j15, j16, j17, j18, j19, j20, j22, j23, j13, j12);
            }

            /* renamed from: component1-0d7_KjU, reason: not valid java name and from getter */
            public final long getRegular() {
                return this.regular;
            }

            /* renamed from: component10-0d7_KjU, reason: not valid java name and from getter */
            public final long getSecondary() {
                return this.secondary;
            }

            /* renamed from: component11-0d7_KjU, reason: not valid java name and from getter */
            public final long getTertiary() {
                return this.tertiary;
            }

            /* renamed from: component2-0d7_KjU, reason: not valid java name and from getter */
            public final long getLight() {
                return this.light;
            }

            /* renamed from: component3-0d7_KjU, reason: not valid java name and from getter */
            public final long getLighter() {
                return this.lighter;
            }

            /* renamed from: component4-0d7_KjU, reason: not valid java name and from getter */
            public final long getReversed() {
                return this.reversed;
            }

            /* renamed from: component5-0d7_KjU, reason: not valid java name and from getter */
            public final long getNegative() {
                return this.negative;
            }

            /* renamed from: component6-0d7_KjU, reason: not valid java name and from getter */
            public final long getPositive() {
                return this.positive;
            }

            /* renamed from: component7-0d7_KjU, reason: not valid java name and from getter */
            public final long getWarning() {
                return this.warning;
            }

            /* renamed from: component8-0d7_KjU, reason: not valid java name and from getter */
            public final long getInfo() {
                return this.info;
            }

            /* renamed from: component9-0d7_KjU, reason: not valid java name and from getter */
            public final long getPrimary() {
                return this.primary;
            }

            /* renamed from: copy-KpyCeHw, reason: not valid java name */
            public final Label m12659copyKpyCeHw(long regular, long light, long lighter, long reversed, long negative, long positive, long warning, long info, long primary, long secondary, long tertiary) {
                return new Label(regular, light, lighter, reversed, negative, positive, warning, info, primary, secondary, tertiary, null);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Label)) {
                    return false;
                }
                Label label = (Label) other;
                return Color.m6105equalsimpl0(this.regular, label.regular) && Color.m6105equalsimpl0(this.light, label.light) && Color.m6105equalsimpl0(this.lighter, label.lighter) && Color.m6105equalsimpl0(this.reversed, label.reversed) && Color.m6105equalsimpl0(this.negative, label.negative) && Color.m6105equalsimpl0(this.positive, label.positive) && Color.m6105equalsimpl0(this.warning, label.warning) && Color.m6105equalsimpl0(this.info, label.info) && Color.m6105equalsimpl0(this.primary, label.primary) && Color.m6105equalsimpl0(this.secondary, label.secondary) && Color.m6105equalsimpl0(this.tertiary, label.tertiary);
            }

            public int hashCode() {
                return (((((((((((((((((((Color.m6111hashCodeimpl(this.regular) * 31) + Color.m6111hashCodeimpl(this.light)) * 31) + Color.m6111hashCodeimpl(this.lighter)) * 31) + Color.m6111hashCodeimpl(this.reversed)) * 31) + Color.m6111hashCodeimpl(this.negative)) * 31) + Color.m6111hashCodeimpl(this.positive)) * 31) + Color.m6111hashCodeimpl(this.warning)) * 31) + Color.m6111hashCodeimpl(this.info)) * 31) + Color.m6111hashCodeimpl(this.primary)) * 31) + Color.m6111hashCodeimpl(this.secondary)) * 31) + Color.m6111hashCodeimpl(this.tertiary);
            }

            public String toString() {
                return "Label(regular=" + Color.m6112toStringimpl(this.regular) + ", light=" + Color.m6112toStringimpl(this.light) + ", lighter=" + Color.m6112toStringimpl(this.lighter) + ", reversed=" + Color.m6112toStringimpl(this.reversed) + ", negative=" + Color.m6112toStringimpl(this.negative) + ", positive=" + Color.m6112toStringimpl(this.positive) + ", warning=" + Color.m6112toStringimpl(this.warning) + ", info=" + Color.m6112toStringimpl(this.info) + ", primary=" + Color.m6112toStringimpl(this.primary) + ", secondary=" + Color.m6112toStringimpl(this.secondary) + ", tertiary=" + Color.m6112toStringimpl(this.tertiary) + ")";
            }

            private Label(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11) {
                this.regular = j;
                this.light = j2;
                this.lighter = j3;
                this.reversed = j4;
                this.negative = j5;
                this.positive = j6;
                this.warning = j7;
                this.info = j8;
                this.primary = j9;
                this.secondary = j10;
                this.tertiary = j11;
            }

            /* renamed from: getRegular-0d7_KjU, reason: not valid java name */
            public final long m12666getRegular0d7_KjU() {
                return this.regular;
            }

            /* renamed from: getLight-0d7_KjU, reason: not valid java name */
            public final long m12661getLight0d7_KjU() {
                return this.light;
            }

            /* renamed from: getLighter-0d7_KjU, reason: not valid java name */
            public final long m12662getLighter0d7_KjU() {
                return this.lighter;
            }

            /* renamed from: getReversed-0d7_KjU, reason: not valid java name */
            public final long m12667getReversed0d7_KjU() {
                return this.reversed;
            }

            /* renamed from: getNegative-0d7_KjU, reason: not valid java name */
            public final long m12663getNegative0d7_KjU() {
                return this.negative;
            }

            /* renamed from: getPositive-0d7_KjU, reason: not valid java name */
            public final long m12664getPositive0d7_KjU() {
                return this.positive;
            }

            /* renamed from: getWarning-0d7_KjU, reason: not valid java name */
            public final long m12670getWarning0d7_KjU() {
                return this.warning;
            }

            /* renamed from: getInfo-0d7_KjU, reason: not valid java name */
            public final long m12660getInfo0d7_KjU() {
                return this.info;
            }

            /* renamed from: getPrimary-0d7_KjU, reason: not valid java name */
            public final long m12665getPrimary0d7_KjU() {
                return this.primary;
            }

            /* renamed from: getSecondary-0d7_KjU, reason: not valid java name */
            public final long m12668getSecondary0d7_KjU() {
                return this.secondary;
            }

            /* renamed from: getTertiary-0d7_KjU, reason: not valid java name */
            public final long m12669getTertiary0d7_KjU() {
                return this.tertiary;
            }
        }
    }
}
