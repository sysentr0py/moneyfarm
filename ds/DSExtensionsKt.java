package com.moneyfarm.ds;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.VectorDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.view.ContextThemeWrapper;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.draw.DrawModifierKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.unit.Dp;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.widget.TextViewCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.LocalLifecycleOwnerKt;
import coil3.Image;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.SuccessResult;
import coil3.size.Size;
import coil3.target.Target;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.model.KeyPath;
import com.airbnb.lottie.value.LottieFrameInfo;
import com.airbnb.lottie.value.SimpleLottieValueCallback;
import com.iceteck.silicompressorr.FileUtils;
import com.mikepenz.iconics.utils.IconicsUtils;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.ds.composables.PreviewUtilsKt;
import com.moneyfarm.ds.theme.MoneyfarmTheme;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.protocol.Message;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;

/* compiled from: DSExtensions.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a4\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005\u001a@\u0010\t\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\u000b\u001a\u00020\u0005\u001al\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u00052\b\b\u0001\u0010\u0011\u001a\u00020\u00052\b\b\u0003\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e\u001a\u0019\u0010\u0014\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001a\u0019\u0010\u0019\u001a\u00020\u0015*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018\u001a1\u0010\u001a\u001a\u00020\u0015*\u00020\u00152\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b \u0010!\u001a\u001d\u0010%\u001a\u0004\u0018\u00010&*\u00020'2\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010)\u001a\u001d\u0010*\u001a\u0004\u0018\u00010&*\u00020'2\n\b\u0001\u0010(\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010)\u001a\u0014\u0010+\u001a\u00020&*\u00020'2\b\b\u0001\u0010,\u001a\u00020\u0005\u001a\u0018\u0010-\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0001\u0010.\u001a\u00020\u0005\u001a4\u0010/\u001a\u00020&*\u0002002\b\u00101\u001a\u0004\u0018\u00010#2\b\u00102\u001a\u0004\u0018\u0001002\b\b\u0002\u00103\u001a\u00020\u00052\n\b\u0002\u00104\u001a\u0004\u0018\u000105\u001a0\u00106\u001a\u00020&*\u0002002\b\u00107\u001a\u0004\u0018\u0001082\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u0005\u001a\u0014\u00109\u001a\u00020&*\u00020'2\b\u0010:\u001a\u0004\u0018\u00010;\u001a\n\u0010<\u001a\u00020&*\u00020'\u001a\u0014\u0010=\u001a\u00020&*\u00020>2\b\b\u0001\u0010?\u001a\u00020\u0005\u001a\u0014\u0010@\u001a\u00020&*\u0002052\b\b\u0001\u0010.\u001a\u00020\u0005\u001a\u0014\u0010A\u001a\u00020&*\u00020B2\b\b\u0001\u0010.\u001a\u00020\u0005\u001a\u0014\u0010C\u001a\u00020&*\u00020>2\b\b\u0001\u0010?\u001a\u00020\u0005\u001a#\u0010D\u001a\u00020&*\u00020>2\u0012\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020G0F\"\u00020G¢\u0006\u0002\u0010H\u001a\u0016\u0010I\u001a\u00020&2\u0006\u0010J\u001a\u0002052\u0006\u0010I\u001a\u00020\u000e\u001a\u0012\u0010K\u001a\u00020&*\u00020'2\u0006\u0010L\u001a\u00020\u0005\u001a\u0014\u00109\u001a\u00020&*\u00020M2\b\u0010:\u001a\u0004\u0018\u00010;\u001a\f\u0010<\u001a\u00020&*\u00020MH\u0002\u001aC\u0010N\u001a\u00020&\"\b\b\u0000\u0010O*\u00020P2\f\u0010Q\u001a\b\u0012\u0004\u0012\u0002HO0R2\b\b\u0002\u0010S\u001a\u00020T2\u0012\u0010U\u001a\u000e\u0012\u0004\u0012\u0002HO\u0012\u0004\u0012\u00020&0VH\u0007¢\u0006\u0002\u0010W\"\u000e\u0010\"\u001a\u00020#X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010$\u001a\u00020#X\u0086T¢\u0006\u0002\n\u0000¨\u0006X"}, d2 = {"vectorDrawable", "Landroid/graphics/drawable/Drawable;", "context", "Landroid/content/Context;", "iconResId", "", "iconSizeDp", "iconPaddingDp", "iconColorRes", "vectorDrawableWithRoundBG", "bgSizeDp", "bgColorRes", "vectorDrawableWithBadge", "showBadge", "", "badgeCount", "badgeTextColorRes", "badgeBgColorRes", "badgeTextSizeRes", "largeVariant", "topBorder", "Landroidx/compose/ui/Modifier;", "stroke", "Landroidx/compose/foundation/BorderStroke;", "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/BorderStroke;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/Modifier;", "bottomBorder", "previewGrid", "strokeColor", "Landroidx/compose/ui/graphics/Color;", "strokeWidth", "Landroidx/compose/ui/unit/Dp;", "strokesDistance", "previewGrid-oMI9zvI", "(Landroidx/compose/ui/Modifier;JFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/ui/Modifier;", "LOREM_IPSUM_SHORT", "", "LOREM_IPSUM_LONG", "setMarginsStyle", "", "Landroid/widget/TextView;", "style", "(Landroid/widget/TextView;Ljava/lang/Integer;)Lkotlin/Unit;", "setTextStyle", "setTextColorRes", "res", "tokenToColor", "colorRes", "setImageFromUrlAndHideIfEmpty", "Landroid/widget/ImageView;", "imageUrl", "placeholderImageView", "gravityValue", "parent", "Landroid/view/View;", "setUniconsIconAndHideIfEmpty", "icon", "Lcom/moneyfarm/ds/IconInterface;", "setTextAndHideIfEmpty", "txt", "", "hideIfEmpty", "setImageResourceAndHideIfEmpty", "Lcom/airbnb/lottie/LottieAnimationView;", "resId", "setBackgroundColorRes", "setCardBackgroundColorRes", "Landroidx/cardview/widget/CardView;", "setAnimationResourceAndHideIfEmpty", "setAnimationCustomization", Message.JsonKeys.PARAMS, "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "(Lcom/airbnb/lottie/LottieAnimationView;[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "elevate", "view", "setTextColorSelector", TypedValues.Custom.S_COLOR, "Lcom/moneyfarm/ds/components/MarkdownView;", "SingleEvent", ExifInterface.GPS_DIRECTION_TRUE, "", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "lifeCycleState", "Landroidx/lifecycle/Lifecycle$State;", "collector", "Lkotlin/Function1;", "(Lkotlinx/coroutines/flow/Flow;Landroidx/lifecycle/Lifecycle$State;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;II)V", "designSystem_playStoreRelease"}, k = 2, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class DSExtensionsKt {
    public static final String LOREM_IPSUM_LONG = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod tempor incididunt ut labore et dolore magna aliqua. Ut enim ad minim veniam, quis nostrud exercitation ullamco laboris nisi ut aliquip ex ea commodo consequat. Duis aute irure dolor in reprehenderit in voluptate velit esse cillum dolore eu fugiat nulla pariatur. Excepteur sint occaecat cupidatat non proident, sunt in culpa qui officia deserunt mollit anim id est laborum.";
    public static final String LOREM_IPSUM_SHORT = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed nam in lacus id sed.";

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SingleEvent$lambda$22(Flow flow, Lifecycle.State state, Function1 function1, int i, int i2, Composer composer, int i3) {
        SingleEvent(flow, state, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Drawable vectorDrawable$default(Context context, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 8) != 0) {
            i3 = 0;
        }
        return vectorDrawable(context, i, i2, i3, i4);
    }

    public static final Drawable vectorDrawable(Context context, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = ContextCompat.getDrawable(context, i);
        Intrinsics.checkNotNull(drawable, "null cannot be cast to non-null type android.graphics.drawable.VectorDrawable");
        VectorDrawable vectorDrawable = (VectorDrawable) drawable;
        vectorDrawable.setColorFilter(new PorterDuffColorFilter(ContextCompat.getColor(context, i4), PorterDuff.Mode.SRC_ATOP));
        int convertDpToPx = IconicsUtils.convertDpToPx(context, Integer.valueOf(i2));
        int convertDpToPx2 = IconicsUtils.convertDpToPx(context, Integer.valueOf(i3));
        Bitmap createBitmap = Bitmap.createBitmap(convertDpToPx, convertDpToPx, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(createBitmap);
        int i5 = convertDpToPx - convertDpToPx2;
        vectorDrawable.setBounds(convertDpToPx2, convertDpToPx2, i5, i5);
        vectorDrawable.draw(canvas);
        return new BitmapDrawable(context.getResources(), createBitmap);
    }

    public static /* synthetic */ Drawable vectorDrawableWithRoundBG$default(Context context, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 4) != 0) {
            i2 = 22;
        }
        int i7 = i2;
        if ((i6 & 8) != 0) {
            i3 = 40;
        }
        return vectorDrawableWithRoundBG(context, i, i7, i3, i4, i5);
    }

    public static final Drawable vectorDrawableWithRoundBG(Context context, int i, int i2, int i3, int i4, int i5) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(ContextCompat.getColor(context, i5));
        Unit unit = Unit.INSTANCE;
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, vectorDrawable(context, i, i2, 0, i4)});
        int convertDpToPx = IconicsUtils.convertDpToPx(context, Integer.valueOf(i3));
        layerDrawable.setLayerSize(0, convertDpToPx, convertDpToPx);
        int convertDpToPx2 = IconicsUtils.convertDpToPx(context, Integer.valueOf(i2));
        layerDrawable.setLayerSize(1, convertDpToPx2, convertDpToPx2);
        layerDrawable.setLayerGravity(0, 17);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    public static final Drawable vectorDrawableWithBadge(Context context, int i, int i2, int i3, int i4, boolean z, int i5, int i6, int i7, int i8, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new LayerDrawable(new Drawable[]{vectorDrawable(context, i, i2, i3, i4), new BadgeDrawable().setup(context, z, i5, i6, i7, i8, z2, i3)});
    }

    public static final Modifier topBorder(Modifier modifier, final BorderStroke stroke, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        ComposerKt.sourceInformationMarkerStart(composer, 755989306, "C(topBorder)N(stroke)118@4715L261:DSExtensions.kt#q3bnpw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(755989306, i, -1, "com.moneyfarm.ds.topBorder (DSExtensions.kt:118)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 656252703, "CC(remember):DSExtensions.kt#9igjgp");
        boolean z = (((i & b.p) ^ 48) > 32 && composer.changed(stroke)) || (i & 48) == 32;
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit unit;
                    unit = DSExtensionsKt.topBorder$lambda$6$lambda$5(BorderStroke.this, (ContentDrawScope) obj);
                    return unit;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(modifier, (Function1) rememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return drawWithContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit topBorder$lambda$6$lambda$5(BorderStroke borderStroke, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        float f = drawWithContent.mo808toPx0680j_4(borderStroke.getWidth());
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() >> 32));
        DrawScope.m6668drawLine1RTmtNc$default(drawWithContent, borderStroke.getBrush(), Offset.m5826constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), f, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    public static final Modifier bottomBorder(Modifier modifier, final BorderStroke stroke, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(stroke, "stroke");
        ComposerKt.sourceInformationMarkerStart(composer, 442482306, "C(bottomBorder)N(stroke)133@5056L318:DSExtensions.kt#q3bnpw");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(442482306, i, -1, "com.moneyfarm.ds.bottomBorder (DSExtensions.kt:133)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 23736576, "CC(remember):DSExtensions.kt#9igjgp");
        boolean z = (((i & b.p) ^ 48) > 32 && composer.changed(stroke)) || (i & 48) == 32;
        Object rememberedValue = composer.rememberedValue();
        if (z || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit bottomBorder$lambda$8$lambda$7;
                    bottomBorder$lambda$8$lambda$7 = DSExtensionsKt.bottomBorder$lambda$8$lambda$7(BorderStroke.this, (ContentDrawScope) obj);
                    return bottomBorder$lambda$8$lambda$7;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(modifier, (Function1) rememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return drawWithContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bottomBorder$lambda$8$lambda$7(BorderStroke borderStroke, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        drawWithContent.drawContent();
        float intBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() >> 32));
        float f = drawWithContent.mo808toPx0680j_4(borderStroke.getWidth());
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)) - (f / 2);
        DrawScope.m6668drawLine1RTmtNc$default(drawWithContent, borderStroke.getBrush(), Offset.m5826constructorimpl((Float.floatToRawIntBits(0.0f) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(intBitsToFloat) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), f, 0, null, 0.0f, null, 0, 496, null);
        return Unit.INSTANCE;
    }

    /* renamed from: previewGrid-oMI9zvI, reason: not valid java name */
    public static final Modifier m11271previewGridoMI9zvI(Modifier previewGrid, final long j, final float f, final float f2, Composer composer, int i, int i2) {
        Intrinsics.checkNotNullParameter(previewGrid, "$this$previewGrid");
        ComposerKt.sourceInformationMarkerStart(composer, -1729357266, "C(previewGrid)N(strokeColor:c#ui.graphics.Color,strokeWidth:c#ui.unit.Dp,strokesDistance:c#ui.unit.Dp)149@5449L6,149@5581L857:DSExtensions.kt#q3bnpw");
        if ((i2 & 1) != 0) {
            j = MoneyfarmTheme.INSTANCE.getColors(composer, 6).getInterface().getFeedback().getNegative().m12547getRegular0d7_KjU();
        }
        boolean z = true;
        if ((i2 & 2) != 0) {
            f = Dp.m8848constructorimpl(1);
        }
        if ((i2 & 4) != 0) {
            f2 = Dp.m8848constructorimpl(16);
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1729357266, i, -1, "com.moneyfarm.ds.previewGrid (DSExtensions.kt:149)");
        }
        Modifier clipToBounds = ClipKt.clipToBounds(previewGrid);
        ComposerKt.sourceInformationMarkerStart(composer, 240018343, "CC(remember):DSExtensions.kt#9igjgp");
        boolean z2 = ((((i & 7168) ^ 3072) > 2048 && composer.changed(f2)) || (i & 3072) == 2048) | ((((i & 896) ^ 384) > 256 && composer.changed(f)) || (i & 384) == 256);
        if ((((i & b.p) ^ 48) <= 32 || !composer.changed(j)) && (i & 48) != 32) {
            z = false;
        }
        boolean z3 = z2 | z;
        Object rememberedValue = composer.rememberedValue();
        if (z3 || rememberedValue == Composer.INSTANCE.getEmpty()) {
            rememberedValue = new Function1() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit previewGrid_oMI9zvI$lambda$10$lambda$9;
                    previewGrid_oMI9zvI$lambda$10$lambda$9 = DSExtensionsKt.previewGrid_oMI9zvI$lambda$10$lambda$9(f2, f, j, (ContentDrawScope) obj);
                    return previewGrid_oMI9zvI$lambda$10$lambda$9;
                }
            };
            composer.updateRememberedValue(rememberedValue);
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        Modifier drawWithContent = DrawModifierKt.drawWithContent(clipToBounds, (Function1) rememberedValue);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return drawWithContent;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit previewGrid_oMI9zvI$lambda$10$lambda$9(float f, float f2, long j, ContentDrawScope drawWithContent) {
        Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
        int i = drawWithContent.mo802roundToPx0680j_4(f);
        int intBitsToFloat = (int) Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (drawWithContent.mo6683getSizeNHjbRc() & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR));
        float f3 = drawWithContent.mo808toPx0680j_4(f2);
        int i2 = -((int) intBitsToFloat2);
        if (i > 0) {
            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i2, intBitsToFloat, i);
            if (i2 <= progressionLastElement) {
                while (true) {
                    float f4 = i2 + intBitsToFloat2;
                    ContentDrawScope contentDrawScope = drawWithContent;
                    DrawScope.m6669drawLineNGM6Ib0$default(contentDrawScope, j, Offset.m5826constructorimpl((Float.floatToRawIntBits(r6) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), f3, 0, null, 0.0f, null, 0, 496, null);
                    DrawScope.m6669drawLineNGM6Ib0$default(contentDrawScope, j, Offset.m5826constructorimpl((Float.floatToRawIntBits(r6) << 32) | (Float.floatToRawIntBits(intBitsToFloat2) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), Offset.m5826constructorimpl((Float.floatToRawIntBits(f4) << 32) | (Float.floatToRawIntBits(0.0f) & PreviewUtilsKt.PREVIEW_LIGHT_BG_COLOR)), f3, 0, null, 0.0f, null, 0, 496, null);
                    if (i2 == progressionLastElement) {
                        break;
                    }
                    i2 += i;
                }
            }
            DrawScope.m6677drawRectnJ9OG0$default(drawWithContent, j, 0L, drawWithContent.mo6683getSizeNHjbRc(), 0.0f, new Stroke(f3, 0.0f, 0, 0, null, 30, null), null, 0, b.l, null);
            drawWithContent.drawContent();
            return Unit.INSTANCE;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + i + FileUtils.HIDDEN_PREFIX);
    }

    public static final Unit setMarginsStyle(TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Unit unit = null;
        if (num == null) {
            return null;
        }
        num.intValue();
        TypedArray obtainStyledAttributes = new ContextThemeWrapper(textView.getContext(), num.intValue()).obtainStyledAttributes(new int[]{R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom});
        Intrinsics.checkNotNullExpressionValue(obtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.setMargins(obtainStyledAttributes.getDimensionPixelSize(0, layoutParams2.leftMargin), obtainStyledAttributes.getDimensionPixelSize(1, layoutParams2.topMargin), obtainStyledAttributes.getDimensionPixelSize(2, layoutParams2.rightMargin), obtainStyledAttributes.getDimensionPixelSize(3, layoutParams2.bottomMargin));
                unit = Unit.INSTANCE;
            }
            return unit;
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static final Unit setTextStyle(TextView textView, Integer num) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (num == null) {
            return null;
        }
        num.intValue();
        TextViewCompat.setTextAppearance(textView, num.intValue());
        TypedArray obtainStyledAttributes = textView.getContext().obtainStyledAttributes(num.intValue(), new int[]{R.attr.lineSpacingMultiplier});
        textView.setLineSpacing(0.0f, obtainStyledAttributes.getFloat(0, 0.0f));
        obtainStyledAttributes.recycle();
        return Unit.INSTANCE;
    }

    public static final void setTextColorRes(TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextColor(ContextCompat.getColor(textView.getContext(), i));
    }

    public static final int tokenToColor(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        new TypedValue();
        return ContextCompat.getColor(context, i);
    }

    public static /* synthetic */ void setImageFromUrlAndHideIfEmpty$default(ImageView imageView, String str, ImageView imageView2, int i, View view, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 17;
        }
        if ((i2 & 8) != 0) {
            view = null;
        }
        setImageFromUrlAndHideIfEmpty(imageView, str, imageView2, i, view);
    }

    public static final void setImageFromUrlAndHideIfEmpty(final ImageView imageView, final String str, final ImageView imageView2, final int i, final View view) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        imageView.setVisibility(str != null && str.length() > 0 ? 0 : 8);
        if (str != null && StringsKt.endsWith$default(str, ".svg", false, 2, (Object) null)) {
            imageView.setVisibility(4);
            final float f = imageView.getResources().getDisplayMetrics().density;
            final int i2 = imageView.getResources().getDisplayMetrics().widthPixels;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageLoader imageLoader = SingletonImageLoader.get(context);
            Context context2 = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            imageLoader.enqueue(new ImageRequest.Builder(context2).data(str).size(Size.ORIGINAL).target(new Target() { // from class: com.moneyfarm.ds.DSExtensionsKt$setImageFromUrlAndHideIfEmpty$$inlined$target$default$1
                @Override // coil3.target.Target
                public void onError(Image error) {
                }

                @Override // coil3.target.Target
                public void onStart(Image placeholder) {
                }

                @Override // coil3.target.Target
                public void onSuccess(Image result) {
                    int min = Math.min(i2, (int) (result.getWidth() * f));
                    Context context3 = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    ImageLoader imageLoader2 = SingletonImageLoader.get(context3);
                    Context context4 = imageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    ImageRequest.Builder target = ImageRequests_androidKt.target(new ImageRequest.Builder(context4).data(str).size(min, (int) (result.getHeight() * (min / result.getWidth()))), imageView);
                    final ImageView imageView3 = imageView;
                    final ImageView imageView4 = imageView2;
                    final View view2 = view;
                    final int i3 = i;
                    imageLoader2.enqueue(target.listener(new ImageRequest.Listener() { // from class: com.moneyfarm.ds.DSExtensionsKt$setImageFromUrlAndHideIfEmpty$1$1
                        @Override // coil3.request.ImageRequest.Listener
                        public void onCancel(ImageRequest imageRequest) {
                            super.onCancel(imageRequest);
                        }

                        @Override // coil3.request.ImageRequest.Listener
                        public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                            super.onError(imageRequest, errorResult);
                        }

                        @Override // coil3.request.ImageRequest.Listener
                        public void onStart(ImageRequest imageRequest) {
                            super.onStart(imageRequest);
                        }

                        @Override // coil3.request.ImageRequest.Listener
                        public void onSuccess(ImageRequest request, SuccessResult result2) {
                            Intrinsics.checkNotNullParameter(request, "request");
                            Intrinsics.checkNotNullParameter(result2, "result");
                            super.onSuccess(request, result2);
                            imageView3.setVisibility(0);
                            ImageView imageView5 = imageView4;
                            if (imageView5 != null) {
                                imageView5.setVisibility(8);
                            }
                            View view3 = view2;
                            ViewGroup.LayoutParams layoutParams = view3 != null ? view3.getLayoutParams() : null;
                            LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 != null) {
                                int i4 = i3;
                                layoutParams2.width = -2;
                                layoutParams2.gravity = i4;
                            }
                        }
                    }).build());
                }
            }).build());
            return;
        }
        Context context3 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        ImageLoader imageLoader2 = SingletonImageLoader.get(context3);
        Context context4 = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        imageLoader2.enqueue(ImageRequests_androidKt.target(new ImageRequest.Builder(context4).data(str), imageView).listener(new ImageRequest.Listener() { // from class: com.moneyfarm.ds.DSExtensionsKt$setImageFromUrlAndHideIfEmpty$2$1
            @Override // coil3.request.ImageRequest.Listener
            public void onCancel(ImageRequest imageRequest) {
                super.onCancel(imageRequest);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                super.onError(imageRequest, errorResult);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onStart(ImageRequest imageRequest) {
                super.onStart(imageRequest);
            }

            @Override // coil3.request.ImageRequest.Listener
            public void onSuccess(ImageRequest request, SuccessResult result) {
                Intrinsics.checkNotNullParameter(request, "request");
                Intrinsics.checkNotNullParameter(result, "result");
                super.onSuccess(request, result);
                imageView.setVisibility(0);
                ImageView imageView3 = imageView2;
                if (imageView3 != null) {
                    imageView3.setVisibility(8);
                }
                View view2 = view;
                ViewGroup.LayoutParams layoutParams = view2 != null ? view2.getLayoutParams() : null;
                LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    int i3 = i;
                    layoutParams2.width = -2;
                    layoutParams2.gravity = i3;
                }
            }
        }).build());
    }

    public static /* synthetic */ void setUniconsIconAndHideIfEmpty$default(ImageView imageView, IconInterface iconInterface, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        setUniconsIconAndHideIfEmpty(imageView, iconInterface, i, i2, i3);
    }

    public static final void setUniconsIconAndHideIfEmpty(ImageView imageView, IconInterface iconInterface, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(imageView, "<this>");
        if (iconInterface == null) {
            imageView.setVisibility(8);
            return;
        }
        Context context = imageView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(iconInterface.drawable(context, i, i2, i3));
        imageView.setVisibility(0);
    }

    public static final void setTextAndHideIfEmpty(TextView textView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(charSequence);
        hideIfEmpty(textView);
    }

    public static final void hideIfEmpty(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        CharSequence text = textView.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        textView.setVisibility(text.length() == 0 ? 8 : 0);
    }

    public static final void setImageResourceAndHideIfEmpty(LottieAnimationView lottieAnimationView, int i) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setImageResource(i);
        lottieAnimationView.setVisibility(i != 0 ? 0 : 8);
    }

    public static final void setBackgroundColorRes(View view, int i) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        view.setBackgroundColor(tokenToColor(context, i));
    }

    public static final void setCardBackgroundColorRes(CardView cardView, int i) {
        Intrinsics.checkNotNullParameter(cardView, "<this>");
        Context context = cardView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        cardView.setCardBackgroundColor(tokenToColor(context, i));
    }

    public static final void setAnimationResourceAndHideIfEmpty(LottieAnimationView lottieAnimationView, int i) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        lottieAnimationView.setAnimation(i);
        lottieAnimationView.setVisibility(i != 0 ? 0 : 8);
    }

    public static final void setAnimationCustomization(final LottieAnimationView lottieAnimationView, final LottieAnimationParam... params) {
        Intrinsics.checkNotNullParameter(lottieAnimationView, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        lottieAnimationView.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda3
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                DSExtensionsKt.setAnimationCustomization$lambda$20(params, lottieAnimationView, lottieComposition);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ColorFilter setAnimationCustomization$lambda$20$lambda$19$lambda$18(LottieAnimationView lottieAnimationView, LottieAnimationParam lottieAnimationParam, LottieFrameInfo lottieFrameInfo) {
        Context context = lottieAnimationView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new PorterDuffColorFilter(tokenToColor(context, lottieAnimationParam.getColorRes()), PorterDuff.Mode.SRC_ATOP);
    }

    public static final void elevate(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        float dimension = view.getResources().getDimension(z ? com.moneyfarm.designSystem.R.dimen.CardElevation2dp : com.moneyfarm.designSystem.R.dimen.CardElevation);
        if (view instanceof CardView) {
            ((CardView) view).setCardElevation(dimension);
        } else {
            view.setElevation(dimension);
        }
    }

    public static final void setTextColorSelector(TextView textView, int i) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextColor(new ColorStateList(new int[][]{new int[]{-16842919}, new int[]{R.attr.state_pressed}}, new int[]{i, Color.argb((int) 127.5f, Color.red(i), Color.green(i), Color.blue(i))}));
    }

    public static final void setTextAndHideIfEmpty(MarkdownView markdownView, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(markdownView, "<this>");
        MarkdownView.setText$default(markdownView, charSequence != null ? charSequence.toString() : null, null, null, 6, null);
        hideIfEmpty(markdownView);
    }

    private static final void hideIfEmpty(MarkdownView markdownView) {
        markdownView.setVisibility(markdownView.getChildCount() == 0 ? 8 : 0);
    }

    public static final <T> void SingleEvent(final Flow<? extends T> sideEffectFlow, Lifecycle.State state, final Function1<? super T, Unit> collector, Composer composer, final int i, final int i2) {
        int i3;
        final Lifecycle.State state2;
        Intrinsics.checkNotNullParameter(sideEffectFlow, "sideEffectFlow");
        Intrinsics.checkNotNullParameter(collector, "collector");
        Composer startRestartGroup = composer.startRestartGroup(1411789303);
        ComposerKt.sourceInformation(startRestartGroup, "C(SingleEvent)N(sideEffectFlow,lifeCycleState,collector)396@14576L7,398@14620L122,398@14589L153:DSExtensions.kt#q3bnpw");
        if ((i & 6) == 0) {
            i3 = (startRestartGroup.changedInstance(sideEffectFlow) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= startRestartGroup.changed(state == null ? -1 : state.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= startRestartGroup.changedInstance(collector) ? 256 : 128;
        }
        int i5 = i3;
        if (!startRestartGroup.shouldExecute((i5 & 147) != 146, i5 & 1)) {
            startRestartGroup.skipToGroupEnd();
            state2 = state;
        } else {
            if (i4 != 0) {
                state = Lifecycle.State.STARTED;
            }
            state2 = state;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1411789303, i5, -1, "com.moneyfarm.ds.SingleEvent (DSExtensions.kt:395)");
            }
            ProvidableCompositionLocal<LifecycleOwner> localLifecycleOwner = LocalLifecycleOwnerKt.getLocalLifecycleOwner();
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object consume = startRestartGroup.consume(localLifecycleOwner);
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            LifecycleOwner lifecycleOwner = (LifecycleOwner) consume;
            ComposerKt.sourceInformationMarkerStart(startRestartGroup, -480137647, "CC(remember):DSExtensions.kt#9igjgp");
            boolean changedInstance = startRestartGroup.changedInstance(lifecycleOwner) | ((i5 & b.p) == 32) | startRestartGroup.changedInstance(sideEffectFlow) | ((i5 & 896) == 256);
            DSExtensionsKt$SingleEvent$1$1 rememberedValue = startRestartGroup.rememberedValue();
            if (changedInstance || rememberedValue == Composer.INSTANCE.getEmpty()) {
                rememberedValue = new DSExtensionsKt$SingleEvent$1$1(lifecycleOwner, state2, sideEffectFlow, collector, null);
                startRestartGroup.updateRememberedValue(rememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(startRestartGroup);
            EffectsKt.LaunchedEffect(sideEffectFlow, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) rememberedValue, startRestartGroup, i5 & 14);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope endRestartGroup = startRestartGroup.endRestartGroup();
        if (endRestartGroup != null) {
            endRestartGroup.updateScope(new Function2() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit SingleEvent$lambda$22;
                    SingleEvent$lambda$22 = DSExtensionsKt.SingleEvent$lambda$22(Flow.this, state2, collector, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    return SingleEvent$lambda$22;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAnimationCustomization$lambda$20(LottieAnimationParam[] lottieAnimationParamArr, final LottieAnimationView lottieAnimationView, LottieComposition lottieComposition) {
        ArrayList arrayList = new ArrayList(lottieAnimationParamArr.length);
        for (final LottieAnimationParam lottieAnimationParam : lottieAnimationParamArr) {
            lottieAnimationView.addValueCallback(lottieAnimationParam.getKeyPath(), (KeyPath) LottieProperty.COLOR_FILTER, (SimpleLottieValueCallback<KeyPath>) new SimpleLottieValueCallback() { // from class: com.moneyfarm.ds.DSExtensionsKt$$ExternalSyntheticLambda5
                @Override // com.airbnb.lottie.value.SimpleLottieValueCallback
                public final Object getValue(LottieFrameInfo lottieFrameInfo) {
                    ColorFilter animationCustomization$lambda$20$lambda$19$lambda$18;
                    animationCustomization$lambda$20$lambda$19$lambda$18 = DSExtensionsKt.setAnimationCustomization$lambda$20$lambda$19$lambda$18(LottieAnimationView.this, lottieAnimationParam, lottieFrameInfo);
                    return animationCustomization$lambda$20$lambda$19$lambda$18;
                }
            });
            arrayList.add(Unit.INSTANCE);
        }
    }
}
