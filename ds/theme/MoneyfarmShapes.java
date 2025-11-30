package com.moneyfarm.ds.theme;

import androidx.compose.foundation.shape.CornerBasedShape;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.adjust.sdk.Constants;
import com.moneyfarm.ds.theme.Dimens;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MoneyfarmShapes.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ds/theme/MoneyfarmShapes;", "", Constants.SMALL, "Landroidx/compose/foundation/shape/CornerBasedShape;", "medium", Constants.LARGE, "extraLarge", "<init>", "(Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;Landroidx/compose/foundation/shape/CornerBasedShape;)V", "getSmall", "()Landroidx/compose/foundation/shape/CornerBasedShape;", "getMedium", "getLarge", "getExtraLarge", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final /* data */ class MoneyfarmShapes {
    public static final int $stable = 0;
    private final CornerBasedShape extraLarge;
    private final CornerBasedShape large;
    private final CornerBasedShape medium;
    private final CornerBasedShape small;

    public MoneyfarmShapes() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ MoneyfarmShapes copy$default(MoneyfarmShapes moneyfarmShapes, CornerBasedShape cornerBasedShape, CornerBasedShape cornerBasedShape2, CornerBasedShape cornerBasedShape3, CornerBasedShape cornerBasedShape4, int i, Object obj) {
        if ((i & 1) != 0) {
            cornerBasedShape = moneyfarmShapes.small;
        }
        if ((i & 2) != 0) {
            cornerBasedShape2 = moneyfarmShapes.medium;
        }
        if ((i & 4) != 0) {
            cornerBasedShape3 = moneyfarmShapes.large;
        }
        if ((i & 8) != 0) {
            cornerBasedShape4 = moneyfarmShapes.extraLarge;
        }
        return moneyfarmShapes.copy(cornerBasedShape, cornerBasedShape2, cornerBasedShape3, cornerBasedShape4);
    }

    /* renamed from: component1, reason: from getter */
    public final CornerBasedShape getSmall() {
        return this.small;
    }

    /* renamed from: component2, reason: from getter */
    public final CornerBasedShape getMedium() {
        return this.medium;
    }

    /* renamed from: component3, reason: from getter */
    public final CornerBasedShape getLarge() {
        return this.large;
    }

    /* renamed from: component4, reason: from getter */
    public final CornerBasedShape getExtraLarge() {
        return this.extraLarge;
    }

    public final MoneyfarmShapes copy(CornerBasedShape small, CornerBasedShape medium, CornerBasedShape large, CornerBasedShape extraLarge) {
        Intrinsics.checkNotNullParameter(small, "small");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(large, "large");
        Intrinsics.checkNotNullParameter(extraLarge, "extraLarge");
        return new MoneyfarmShapes(small, medium, large, extraLarge);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoneyfarmShapes)) {
            return false;
        }
        MoneyfarmShapes moneyfarmShapes = (MoneyfarmShapes) other;
        return Intrinsics.areEqual(this.small, moneyfarmShapes.small) && Intrinsics.areEqual(this.medium, moneyfarmShapes.medium) && Intrinsics.areEqual(this.large, moneyfarmShapes.large) && Intrinsics.areEqual(this.extraLarge, moneyfarmShapes.extraLarge);
    }

    public int hashCode() {
        return (((((this.small.hashCode() * 31) + this.medium.hashCode()) * 31) + this.large.hashCode()) * 31) + this.extraLarge.hashCode();
    }

    public String toString() {
        return "MoneyfarmShapes(small=" + this.small + ", medium=" + this.medium + ", large=" + this.large + ", extraLarge=" + this.extraLarge + ")";
    }

    public MoneyfarmShapes(CornerBasedShape small, CornerBasedShape medium, CornerBasedShape large, CornerBasedShape extraLarge) {
        Intrinsics.checkNotNullParameter(small, "small");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(large, "large");
        Intrinsics.checkNotNullParameter(extraLarge, "extraLarge");
        this.small = small;
        this.medium = medium;
        this.large = large;
        this.extraLarge = extraLarge;
    }

    public /* synthetic */ MoneyfarmShapes(RoundedCornerShape roundedCornerShape, RoundedCornerShape roundedCornerShape2, RoundedCornerShape roundedCornerShape3, RoundedCornerShape roundedCornerShape4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.ShapeSize.INSTANCE.m12341getSmallD9Ej5fM()) : roundedCornerShape, (i & 2) != 0 ? RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.ShapeSize.INSTANCE.m12340getMediumD9Ej5fM()) : roundedCornerShape2, (i & 4) != 0 ? RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.ShapeSize.INSTANCE.m12339getLargeD9Ej5fM()) : roundedCornerShape3, (i & 8) != 0 ? RoundedCornerShapeKt.m1586RoundedCornerShape0680j_4(Dimens.ShapeSize.INSTANCE.m12338getExtraLargeD9Ej5fM()) : roundedCornerShape4);
    }

    public final CornerBasedShape getSmall() {
        return this.small;
    }

    public final CornerBasedShape getMedium() {
        return this.medium;
    }

    public final CornerBasedShape getLarge() {
        return this.large;
    }

    public final CornerBasedShape getExtraLarge() {
        return this.extraLarge;
    }
}
