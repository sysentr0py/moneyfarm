package com.moneyfarm.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.databinding.UiComponentPortfolioSelectorPerformanceBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.components.MarkdownView;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import io.sentry.Session;
import jp.wasabeef.blurry.BlurTask;
import jp.wasabeef.blurry.Blurry;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PerformanceInfoboxLayout.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011J\b\u0010\u0014\u001a\u00020\u0007H\u0002R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/moneyfarm/ui/PerformanceInfoboxLayout;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioSelectorPerformanceBinding;", "setupComponent", "", "blur", "", "futureValueWithInterests", "", "themesPercentage", "futureValueWithInterestsThemes", "getBlurColor", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PerformanceInfoboxLayout extends FrameLayout {
    public static final int BLUR_RADIUS = 20;
    public static final int BLUR_SAMPLING = 2;
    private final UiComponentPortfolioSelectorPerformanceBinding binding;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxLayout(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PerformanceInfoboxLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioSelectorPerformanceBinding inflate = UiComponentPortfolioSelectorPerformanceBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.blurTextView.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17427x598b41d6(), new MfSParam[0]));
        inflate.lockImageView.setImageDrawable(IconInterface.withRoundBG$default(HugeIcons.INSTANCE.getIcon("square-lock-02"), context, 20, 0, R.color.InterfaceNeutralStrong, R.color.InterfaceNeutralLightest, 4, null));
    }

    public /* synthetic */ PerformanceInfoboxLayout(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setupComponent(boolean blur, double futureValueWithInterests, double themesPercentage, double futureValueWithInterestsThemes) {
        UiComponentPortfolioSelectorPerformanceBinding uiComponentPortfolioSelectorPerformanceBinding = this.binding;
        uiComponentPortfolioSelectorPerformanceBinding.performanceBefore.setupComponent(futureValueWithInterests);
        uiComponentPortfolioSelectorPerformanceBinding.performanceAfter.setupComponent(themesPercentage, futureValueWithInterestsThemes, futureValueWithInterestsThemes - futureValueWithInterests);
        if (blur) {
            if (blur) {
                TextView blurTextView = this.binding.blurTextView;
                Intrinsics.checkNotNullExpressionValue(blurTextView, "blurTextView");
                blurTextView.setVisibility(0);
                ImageView lockImageView = this.binding.lockImageView;
                Intrinsics.checkNotNullExpressionValue(lockImageView, "lockImageView");
                lockImageView.setVisibility(0);
                ((ConstraintLayout) this.binding.performanceBefore.findViewById(com.moneyfarm.R.id.rootLayout)).setBackground(null);
                PerformanceInfoboxThemes performanceInfoboxThemes = this.binding.performanceAfter;
                ((ConstraintLayout) performanceInfoboxThemes.findViewById(com.moneyfarm.R.id.rootLayout)).setBackground(null);
                ((MarkdownView) performanceInfoboxThemes.findViewById(com.moneyfarm.R.id.markdownSurplus)).setBackgroundResource(R.color.SpaceSurfaceRegular);
                this.binding.getRoot().post(new Runnable() { // from class: com.moneyfarm.ui.PerformanceInfoboxLayout$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        PerformanceInfoboxLayout.setupComponent$lambda$4(PerformanceInfoboxLayout.this);
                    }
                });
                return;
            }
            ImageView blurImage = this.binding.blurImage;
            Intrinsics.checkNotNullExpressionValue(blurImage, "blurImage");
            blurImage.setVisibility(8);
            TextView blurTextView2 = this.binding.blurTextView;
            Intrinsics.checkNotNullExpressionValue(blurTextView2, "blurTextView");
            blurTextView2.setVisibility(8);
            ImageView lockImageView2 = this.binding.lockImageView;
            Intrinsics.checkNotNullExpressionValue(lockImageView2, "lockImageView");
            lockImageView2.setVisibility(8);
            ((ConstraintLayout) this.binding.performanceBefore.findViewById(com.moneyfarm.R.id.rootLayout)).setBackgroundResource(com.moneyfarm.R.drawable.selection_view_selector);
            ((ConstraintLayout) this.binding.performanceAfter.findViewById(com.moneyfarm.R.id.rootLayout)).setBackgroundResource(com.moneyfarm.R.drawable.selection_view_selector);
            ((MarkdownView) this.binding.performanceAfter.findViewById(com.moneyfarm.R.id.markdownSurplus)).setBackgroundResource(com.moneyfarm.R.drawable.positive_background_neutral_border);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$4(final PerformanceInfoboxLayout performanceInfoboxLayout) {
        Blurry.with(performanceInfoboxLayout.getContext()).radius(20).sampling(2).color(performanceInfoboxLayout.getBlurColor()).capture(performanceInfoboxLayout.binding.getRoot()).getAsync(new BlurTask.Callback() { // from class: com.moneyfarm.ui.PerformanceInfoboxLayout$$ExternalSyntheticLambda0
            @Override // jp.wasabeef.blurry.BlurTask.Callback
            public final void done(Bitmap bitmap) {
                PerformanceInfoboxLayout.setupComponent$lambda$4$lambda$3(PerformanceInfoboxLayout.this, bitmap);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$4$lambda$3(PerformanceInfoboxLayout performanceInfoboxLayout, Bitmap bitmap) {
        ImageView imageView = performanceInfoboxLayout.binding.blurImage;
        imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmap));
        Intrinsics.checkNotNull(imageView);
        imageView.setVisibility(0);
    }

    private final int getBlurColor() {
        int color = getResources().getColor(R.color.SpaceSurfaceRegular, getContext().getTheme());
        return Color.argb(200, Color.red(color), Color.green(color), Color.blue(color));
    }
}
