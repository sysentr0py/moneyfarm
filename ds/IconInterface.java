package com.moneyfarm.ds;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import com.mikepenz.iconics.IconicsDrawable;
import com.mikepenz.iconics.typeface.IIcon;
import com.mikepenz.iconics.utils.IconicsConvertersKt;
import com.mikepenz.iconics.utils.IconicsUtils;
import com.moneyfarm.designSystem.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IconInterface.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u0000 \u001b2\u00020\u00012\u00020\u0002:\u0001\u001bJ,\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\bH\u0016J8\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\bH\u0016JB\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\b\b\u0001\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H\u0016J\\\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\b2\b\b\u0001\u0010\u0015\u001a\u00020\b2\b\b\u0001\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0016Jf\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\n\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u0015\u001a\u00020\b2\b\b\u0001\u0010\u0016\u001a\u00020\b2\b\b\u0003\u0010\u001a\u001a\u00020\b2\b\b\u0002\u0010\u0017\u001a\u00020\u0013H\u0016¨\u0006\u001cÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/ds/IconInterface;", "Lcom/mikepenz/iconics/typeface/IIcon;", "Landroid/os/Parcelable;", "drawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "iconSizeDp", "", "iconPaddingDp", "iconColorRes", "withRoundBG", "bgSizeDp", "bgColorRes", "withRoundCornerBG", "cornerRadius", "", "withBadge", "showBadge", "", "badgeCount", "badgeTextColorRes", "badgeBgColorRes", "largeVariant", "badgeValue", "", "badgeTextSizeRes", "BadgeDefaults", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public interface IconInterface extends IIcon, Parcelable {

    /* renamed from: BadgeDefaults, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;
    public static final int ICON_PADDING_DP = 0;

    /* compiled from: IconInterface.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final class DefaultImpls {
        public static String getFormattedName(IconInterface iconInterface) {
            return IIcon.DefaultImpls.getFormattedName(iconInterface);
        }

        @Deprecated
        public static Drawable drawable(IconInterface iconInterface, Context context, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(context, "context");
            return IconInterface.super.drawable(context, i, i2, i3);
        }

        @Deprecated
        public static Drawable withRoundBG(IconInterface iconInterface, Context context, int i, int i2, int i3, int i4) {
            Intrinsics.checkNotNullParameter(context, "context");
            return IconInterface.super.withRoundBG(context, i, i2, i3, i4);
        }

        @Deprecated
        public static Drawable withRoundCornerBG(IconInterface iconInterface, Context context, int i, int i2, int i3, int i4, float f) {
            Intrinsics.checkNotNullParameter(context, "context");
            return IconInterface.super.withRoundCornerBG(context, i, i2, i3, i4, f);
        }

        @Deprecated
        public static Drawable withBadge(IconInterface iconInterface, Context context, int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            return IconInterface.super.withBadge(context, i, i2, i3, z, i4, i5, i6, z2);
        }

        @Deprecated
        public static Drawable withBadge(IconInterface iconInterface, Context context, int i, int i2, int i3, boolean z, String badgeValue, int i4, int i5, int i6, boolean z2) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(badgeValue, "badgeValue");
            return IconInterface.super.withBadge(context, i, i2, i3, z, badgeValue, i4, i5, i6, z2);
        }
    }

    static /* synthetic */ Drawable drawable$default(IconInterface iconInterface, Context context, int i, int i2, int i3, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: drawable");
        }
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        return iconInterface.drawable(context, i, i2, i3);
    }

    default Drawable drawable(Context context, final int iconSizeDp, final int iconPaddingDp, final int iconColorRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new IconicsDrawable(context, this).apply(new Function1() { // from class: com.moneyfarm.ds.IconInterface$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit drawable$lambda$0;
                drawable$lambda$0 = IconInterface.drawable$lambda$0(iconSizeDp, iconPaddingDp, iconColorRes, (IconicsDrawable) obj);
                return drawable$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    static Unit drawable$lambda$0(int i, int i2, int i3, IconicsDrawable apply) {
        Intrinsics.checkNotNullParameter(apply, "$this$apply");
        IconicsConvertersKt.setSizeDp(apply, i);
        IconicsConvertersKt.setPaddingDp(apply, i2);
        IconicsConvertersKt.setColorRes(apply, i3);
        return Unit.INSTANCE;
    }

    static /* synthetic */ Drawable withRoundBG$default(IconInterface iconInterface, Context context, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withRoundBG");
        }
        if ((i5 & 2) != 0) {
            i = 22;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = 40;
        }
        return iconInterface.withRoundBG(context, i6, i2, i3, i4);
    }

    default Drawable withRoundBG(Context context, int iconSizeDp, int bgSizeDp, int iconColorRes, int bgColorRes) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(ContextCompat.getColor(context, bgColorRes));
        Unit unit = Unit.INSTANCE;
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawable(context, iconSizeDp, 0, iconColorRes)});
        int convertDpToPx = IconicsUtils.convertDpToPx(context, Integer.valueOf(bgSizeDp));
        layerDrawable.setLayerSize(0, convertDpToPx, convertDpToPx);
        int convertDpToPx2 = IconicsUtils.convertDpToPx(context, Integer.valueOf(iconSizeDp));
        layerDrawable.setLayerSize(1, convertDpToPx2, convertDpToPx2);
        layerDrawable.setLayerGravity(0, 17);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    static /* synthetic */ Drawable withRoundCornerBG$default(IconInterface iconInterface, Context context, int i, int i2, int i3, int i4, float f, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withRoundCornerBG");
        }
        if ((i5 & 2) != 0) {
            i = 22;
        }
        int i6 = i;
        if ((i5 & 4) != 0) {
            i2 = 40;
        }
        int i7 = i2;
        if ((i5 & 32) != 0) {
            f = 2.0f;
        }
        return iconInterface.withRoundCornerBG(context, i6, i7, i3, i4, f);
    }

    default Drawable withRoundCornerBG(Context context, int iconSizeDp, int bgSizeDp, int iconColorRes, int bgColorRes, float cornerRadius) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{cornerRadius, cornerRadius, cornerRadius, cornerRadius, cornerRadius, cornerRadius, cornerRadius, cornerRadius}, null, null));
        shapeDrawable.getPaint().setColor(ContextCompat.getColor(context, bgColorRes));
        Unit unit = Unit.INSTANCE;
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawable(context, iconSizeDp, 0, iconColorRes)});
        int convertDpToPx = IconicsUtils.convertDpToPx(context, Integer.valueOf(bgSizeDp));
        layerDrawable.setLayerSize(0, convertDpToPx, convertDpToPx);
        int convertDpToPx2 = IconicsUtils.convertDpToPx(context, Integer.valueOf(iconSizeDp));
        layerDrawable.setLayerSize(1, convertDpToPx2, convertDpToPx2);
        layerDrawable.setLayerGravity(0, 17);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    static /* synthetic */ Drawable withBadge$default(IconInterface iconInterface, Context context, int i, int i2, int i3, boolean z, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withBadge");
        }
        if ((i7 & 4) != 0) {
            i2 = 0;
        }
        if ((i7 & 32) != 0) {
            i4 = -1;
        }
        if ((i7 & 256) != 0) {
            z2 = false;
        }
        return iconInterface.withBadge(context, i, i2, i3, z, i4, i5, i6, z2);
    }

    default Drawable withBadge(Context context, int iconSizeDp, int iconPaddingDp, int iconColorRes, boolean showBadge, int badgeCount, int badgeTextColorRes, int badgeBgColorRes, boolean largeVariant) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LayerDrawable(new Drawable[]{drawable(context, iconSizeDp, iconPaddingDp, iconColorRes), new BadgeDrawable().setup(context, showBadge, badgeCount, badgeTextColorRes, badgeBgColorRes, largeVariant ? R.dimen.Typography_Badge_Large : INSTANCE.getBadgeTextSizeRes(), largeVariant, iconPaddingDp)});
    }

    static /* synthetic */ Drawable withBadge$default(IconInterface iconInterface, Context context, int i, int i2, int i3, boolean z, String str, int i4, int i5, int i6, boolean z2, int i7, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: withBadge");
        }
        if ((i7 & 4) != 0) {
            i2 = 0;
        }
        if ((i7 & 32) != 0) {
            str = "";
        }
        if ((i7 & 256) != 0) {
            i6 = INSTANCE.getBadgeTextSizeRes();
        }
        if ((i7 & 512) != 0) {
            z2 = false;
        }
        return iconInterface.withBadge(context, i, i2, i3, z, str, i4, i5, i6, z2);
    }

    default Drawable withBadge(Context context, int iconSizeDp, int iconPaddingDp, int iconColorRes, boolean showBadge, String badgeValue, int badgeTextColorRes, int badgeBgColorRes, int badgeTextSizeRes, boolean largeVariant) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(badgeValue, "badgeValue");
        return new LayerDrawable(new Drawable[]{drawable(context, iconSizeDp, iconPaddingDp, iconColorRes), new BadgeDrawable().setup(context, showBadge, badgeValue, badgeTextColorRes, badgeBgColorRes, largeVariant ? INSTANCE.getBadgeTextSizeLargeRes() : badgeTextSizeRes, largeVariant, iconPaddingDp)});
    }

    /* compiled from: IconInterface.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0016\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/ds/IconInterface$BadgeDefaults;", "", "<init>", "()V", "ICON_PADDING_DP", "", "badgeTextSizeRes", "getBadgeTextSizeRes", "()I", "badgeTextSizeLargeRes", "getBadgeTextSizeLargeRes", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.ds.IconInterface$BadgeDefaults, reason: from kotlin metadata */
    /* loaded from: classes9.dex */
    public static final class Companion {
        public static final int ICON_PADDING_DP = 0;
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final int badgeTextSizeRes = R.dimen.Typography_Badge;
        private static final int badgeTextSizeLargeRes = R.dimen.Typography_Badge_Large;

        private Companion() {
        }

        public final int getBadgeTextSizeRes() {
            return badgeTextSizeRes;
        }

        public final int getBadgeTextSizeLargeRes() {
            return badgeTextSizeLargeRes;
        }
    }
}
