package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.moneyfarm.databinding.UiComponentLizardPageHeaderBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.LottieAnimationParam;
import com.moneyfarm.ds.components.MarkdownView;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LizardPageHeader.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001bB'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJG\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132'\b\u0002\u0010\u0015\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0013¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentLizardPageHeaderBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentLizardPageHeaderBinding;", "setup", "", "illustration", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "title", "", "markdown", "customLinkHandler", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "Illustration", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LizardPageHeader extends LinearLayout {
    public static final int $stable = 8;
    private final UiComponentLizardPageHeaderBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LizardPageHeader(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LizardPageHeader(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LizardPageHeader(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentLizardPageHeaderBinding inflate = UiComponentLizardPageHeaderBinding.inflate(LayoutInflater.from(context), this);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        setOrientation(1);
        MarkdownView.setTextColorRes$default(inflate.markdownView, Integer.valueOf(R.color.TextParagraphRegular), null, 2, null);
    }

    public /* synthetic */ LizardPageHeader(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final UiComponentLizardPageHeaderBinding getBinding() {
        return this.binding;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setup$default(LizardPageHeader lizardPageHeader, Illustration illustration, String str, String str2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            function1 = null;
        }
        lizardPageHeader.setup(illustration, str, str2, function1);
    }

    public final void setup(Illustration illustration, String title, String markdown, Function1<? super String, Boolean> customLinkHandler) {
        Intrinsics.checkNotNullParameter(illustration, "illustration");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        final LottieAnimationView lottieAnimationView = this.binding.illustration;
        if (illustration instanceof Illustration.Animation) {
            Illustration.Animation animation = (Illustration.Animation) illustration;
            lottieAnimationView.setAnimation(animation.getAnim());
            lottieAnimationView.setRepeatCount(0);
            Intrinsics.checkNotNull(lottieAnimationView);
            LottieAnimationParam[] extraAnimationParams = animation.getExtraAnimationParams();
            DSExtensionsKt.setAnimationCustomization(lottieAnimationView, (LottieAnimationParam[]) Arrays.copyOf(extraAnimationParams, extraAnimationParams.length));
            long animationDelay = animation.getAnimationDelay();
            if (animationDelay <= 0) {
                lottieAnimationView.playAnimation();
            } else {
                lottieAnimationView.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView.this.playAnimation();
                    }
                }, animationDelay);
            }
            isNotAttached.setImageResourceSize(lottieAnimationView, animation.getSize(), animation.getSize());
        } else {
            if (!(illustration instanceof Illustration.Drawable)) {
                throw new NoWhenBranchMatchedException();
            }
            lottieAnimationView.setImageResource(((Illustration.Drawable) illustration).getResId());
        }
        this.binding.title.setText(title);
        MarkdownView.setText$default(this.binding.markdownView, markdown, null, customLinkHandler, 2, null);
    }

    /* compiled from: LizardPageHeader.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0006\u0007R\u0014\u0010\u0002\u001a\u00020\u00038gX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "", RRWebVideoEvent.JsonKeys.SIZE, "", "getSize", "()I", "Drawable", "Animation", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Animation;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Drawable;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Illustration {
        int getSize();

        /* compiled from: LizardPageHeader.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Drawable;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "resId", "", "<init>", "(I)V", "getResId", "()I", RRWebVideoEvent.JsonKeys.SIZE, "getSize", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class Drawable implements Illustration {
            public static final int $stable = 0;
            private final int resId;
            private final int size = com.moneyfarm.R.dimen.life_insurance_lizard_header_drawable;

            public static /* synthetic */ Drawable copy$default(Drawable drawable, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = drawable.resId;
                }
                return drawable.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getResId() {
                return this.resId;
            }

            public final Drawable copy(int resId) {
                return new Drawable(resId);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Drawable) && this.resId == ((Drawable) other).resId;
            }

            public int hashCode() {
                return Integer.hashCode(this.resId);
            }

            public String toString() {
                return "Drawable(resId=" + this.resId + ")";
            }

            public Drawable(int i) {
                this.resId = i;
            }

            public final int getResId() {
                return this.resId;
            }

            @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader.Illustration
            public int getSize() {
                return this.size;
            }
        }

        /* compiled from: LizardPageHeader.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\f¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration$Animation;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/LizardPageHeader$Illustration;", "anim", "", "animationDelay", "", "extraAnimationParams", "", "Lcom/moneyfarm/ds/LottieAnimationParam;", "<init>", "(IJ[Lcom/moneyfarm/ds/LottieAnimationParam;)V", "getAnim", "()I", "getAnimationDelay", "()J", "getExtraAnimationParams", "()[Lcom/moneyfarm/ds/LottieAnimationParam;", "[Lcom/moneyfarm/ds/LottieAnimationParam;", RRWebVideoEvent.JsonKeys.SIZE, "getSize", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Animation implements Illustration {
            public static final int $stable = 8;
            private final int anim;
            private final long animationDelay;
            private final LottieAnimationParam[] extraAnimationParams;
            private final int size;

            public Animation(int i, long j, LottieAnimationParam[] extraAnimationParams) {
                Intrinsics.checkNotNullParameter(extraAnimationParams, "extraAnimationParams");
                this.anim = i;
                this.animationDelay = j;
                this.extraAnimationParams = extraAnimationParams;
                this.size = com.moneyfarm.R.dimen.life_insurance_lizard_header_animation;
            }

            public /* synthetic */ Animation(int i, long j, LottieAnimationParam[] lottieAnimationParamArr, int i2, DefaultConstructorMarker defaultConstructorMarker) {
                this(i, (i2 & 2) != 0 ? 0L : j, lottieAnimationParamArr);
            }

            public final int getAnim() {
                return this.anim;
            }

            public final long getAnimationDelay() {
                return this.animationDelay;
            }

            public final LottieAnimationParam[] getExtraAnimationParams() {
                return this.extraAnimationParams;
            }

            @Override // com.moneyfarm.sections.portfolioapplication.lifeinsurance.LizardPageHeader.Illustration
            public int getSize() {
                return this.size;
            }
        }
    }
}
