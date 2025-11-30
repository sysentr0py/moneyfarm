package com.moneyfarm.ui.carousel;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.imageview.ShapeableImageView;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.databinding.UiComponentBottomSheetStoryBinding;
import com.moneyfarm.databinding.UiComponentBottomSheetStoryHintBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.carousel.tracking.IStoryCarouselTracking;
import com.onfido.android.sdk.capture.internal.analytics.inhouse.domain.AnalyticsPropertyKeys;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;

/* compiled from: AbsStoryCarouselView.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\u00020\u0004:\u0002PQB\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0007\u0010\u000bB#\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u0007\u0010\u000eJ\b\u0010%\u001a\u00020&H\u0003J\u000e\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020)J\u0017\u0010*\u001a\u00020&2\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010,J\u0017\u0010-\u001a\u00020&2\n\b\u0003\u0010+\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010,J\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010/\u001a\u00020\u001bJ\u0014\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u00101\u001a\u00020 J\u0012\u00102\u001a\u00020&2\b\b\u0002\u00103\u001a\u00020\rH\u0004J(\u00104\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u001a\u00105\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020&\u0018\u000106J\u0006\u00107\u001a\u00020\rJ\u0010\u00108\u001a\u00020&2\u0006\u00109\u001a\u00020\rH\u0002J\b\u0010:\u001a\u00020&H\u0002J\b\u0010;\u001a\u00020&H\u0002J\u0010\u0010<\u001a\u00020&2\u0006\u0010=\u001a\u00020>H\u0002J\b\u0010?\u001a\u00020&H\u0002J\b\u0010@\u001a\u00020AH\u0004J\u0012\u0010B\u001a\u00020)2\b\u0010C\u001a\u0004\u0018\u00010DH\u0002J\b\u0010E\u001a\u00020&H\u0003Jb\u0010F\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010H2\u001a\u0010I\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020&\u0018\u0001062\n\b\u0002\u0010J\u001a\u0004\u0018\u00010H2\u001c\b\u0002\u0010K\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0000\u0012\u0004\u0012\u00020&\u0018\u0001062\b\b\u0002\u0010L\u001a\u00020\rH\u0004J\u0016\u0010M\u001a\u00020&*\u00020\u00022\b\u0010N\u001a\u0004\u0018\u00010OH\u0004R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006R"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView;", "StoryModel", "Landroid/widget/FrameLayout;", "Lcom/moneyfarm/ui/carousel/IStoryCarouselAdapter;", "Lorg/koin/core/component/KoinComponent;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/moneyfarm/databinding/UiComponentBottomSheetStoryBinding;", "getBinding", "()Lcom/moneyfarm/databinding/UiComponentBottomSheetStoryBinding;", "binding$delegate", "Lkotlin/Lazy;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "getPreferencesManager", "()Lcom/moneyfarm/core/utils/PreferencesManager;", "preferencesManager$delegate", "mStoryCarouselTracking", "Lcom/moneyfarm/ui/carousel/tracking/IStoryCarouselTracking;", "xActionDown", "", "mCurrentPositionItem", "mFragmentManager", "Landroidx/fragment/app/FragmentManager;", "getMFragmentManager", "()Landroidx/fragment/app/FragmentManager;", "setMFragmentManager", "(Landroidx/fragment/app/FragmentManager;)V", "initCarousel", "", "setNestedScrollViewFillViewport", "isFillViewport", "", "setCustomBG", "res", "(Ljava/lang/Integer;)V", "setCustomBGColor", "setStoryCarouselTracking", "storyCarouselTracking", "setFragmentManager", "fragmentManager", "notifyStorySetChanged", "initialPosition", "setOnCloseListener", "onCloseListener", "Lkotlin/Function1;", "getStoryPosition", "setCurrentPosition", "position", "goBackward", "goForward", "moveBetweenSteps", AnalyticsPropertyKeys.STEP, "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$Step;", "onRenderIndicators", "getStoryMainContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "handleTouchEvent", "ev", "Landroid/view/MotionEvent;", "showHint", "setupCtas", "ctaLabel", "", "ctaFunction", "secondaryCtaLabel", "secondaryCtaFunction", "ctaContainerBackground", "inflateCustomView", "customView", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView;", "Step", "CustomView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public abstract class AbsStoryCarouselView<StoryModel> extends FrameLayout implements IStoryCarouselAdapter<StoryModel>, KoinComponent {
    public static final int $stable = 8;

    /* renamed from: binding$delegate, reason: from kotlin metadata */
    private final Lazy binding;
    private int mCurrentPositionItem;
    private FragmentManager mFragmentManager;
    private IStoryCarouselTracking mStoryCarouselTracking;

    /* renamed from: preferencesManager$delegate, reason: from kotlin metadata */
    private final Lazy preferencesManager;
    private float xActionDown;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    /* compiled from: AbsStoryCarouselView.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$Step;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PlusOne", "MinusOne", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Step extends Enum<Step> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Step[] $VALUES;
        private final int value;
        public static final Step PlusOne = new Step("PlusOne", 0, 1);
        public static final Step MinusOne = new Step("MinusOne", 1, -1);

        private static final /* synthetic */ Step[] $values() {
            return new Step[]{PlusOne, MinusOne};
        }

        public static EnumEntries<Step> getEntries() {
            return $ENTRIES;
        }

        public static Step valueOf(String str) {
            return (Step) Enum.valueOf(Step.class, str);
        }

        public static Step[] values() {
            return (Step[]) $VALUES.clone();
        }

        private Step(String str, int i, int i2) {
            super(str, i);
            this.value = i2;
        }

        public final int getValue() {
            return this.value;
        }

        static {
            Step[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsStoryCarouselView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                UiComponentBottomSheetStoryBinding binding_delegate$lambda$0;
                binding_delegate$lambda$0 = AbsStoryCarouselView.binding_delegate$lambda$0(AbsStoryCarouselView.this);
                return binding_delegate$lambda$0;
            }
        });
        final AbsStoryCarouselView<StoryModel> absStoryCarouselView = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferencesManager = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$special$$inlined$inject$default$1
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier2, function0);
            }
        });
        this.mCurrentPositionItem = -1;
        initCarousel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsStoryCarouselView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                UiComponentBottomSheetStoryBinding binding_delegate$lambda$0;
                binding_delegate$lambda$0 = AbsStoryCarouselView.binding_delegate$lambda$0(AbsStoryCarouselView.this);
                return binding_delegate$lambda$0;
            }
        });
        final AbsStoryCarouselView<StoryModel> absStoryCarouselView = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferencesManager = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$special$$inlined$inject$default$2
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier2, function0);
            }
        });
        this.mCurrentPositionItem = -1;
        initCarousel();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AbsStoryCarouselView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                UiComponentBottomSheetStoryBinding binding_delegate$lambda$0;
                binding_delegate$lambda$0 = AbsStoryCarouselView.binding_delegate$lambda$0(AbsStoryCarouselView.this);
                return binding_delegate$lambda$0;
            }
        });
        final AbsStoryCarouselView<StoryModel> absStoryCarouselView = this;
        LazyThreadSafetyMode defaultLazyMode = KoinPlatformTools.INSTANCE.defaultLazyMode();
        final Qualifier qualifier = null;
        final Object[] objArr = 0 == true ? 1 : 0;
        this.preferencesManager = LazyKt.lazy(defaultLazyMode, (Function0) new Function0<PreferencesManager>() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$special$$inlined$inject$default$3
            /* JADX WARN: Type inference failed for: r0v5, types: [com.moneyfarm.core.utils.PreferencesManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final PreferencesManager invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier2 = qualifier;
                Function0<? extends ParametersHolder> function0 = objArr;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(PreferencesManager.class), qualifier2, function0);
            }
        });
        this.mCurrentPositionItem = -1;
        initCarousel();
    }

    public static final UiComponentBottomSheetStoryBinding binding_delegate$lambda$0(AbsStoryCarouselView absStoryCarouselView) {
        UiComponentBottomSheetStoryBinding inflate = UiComponentBottomSheetStoryBinding.inflate(LayoutInflater.from(absStoryCarouselView.getContext()), absStoryCarouselView, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    public final UiComponentBottomSheetStoryBinding getBinding() {
        return (UiComponentBottomSheetStoryBinding) this.binding.getValue();
    }

    public final PreferencesManager getPreferencesManager() {
        return (PreferencesManager) this.preferencesManager.getValue();
    }

    protected final FragmentManager getMFragmentManager() {
        return this.mFragmentManager;
    }

    protected final void setMFragmentManager(FragmentManager fragmentManager) {
        this.mFragmentManager = fragmentManager;
    }

    private final void initCarousel() {
        getBinding().storyWrapperContainer.addView(onCreateStoryView(this));
        getBinding().touchInterceptor.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean initCarousel$lambda$1;
                initCarousel$lambda$1 = AbsStoryCarouselView.initCarousel$lambda$1(AbsStoryCarouselView.this, view, motionEvent);
                return initCarousel$lambda$1;
            }
        });
        getBinding().bottomSheetBG.setShapeAppearanceModel(getBinding().bottomSheetBG.getShapeAppearanceModel().toBuilder().setTopLeftCorner(0, getResources().getDimension(R.dimen.CommonMargin16)).setTopRightCorner(0, getResources().getDimension(R.dimen.CommonMargin16)).build());
        getBinding().bottomSheetAsset.setShapeAppearanceModel(getBinding().bottomSheetAsset.getShapeAppearanceModel().toBuilder().setTopLeftCorner(0, getResources().getDimension(R.dimen.CommonMargin16)).setTopRightCorner(0, getResources().getDimension(R.dimen.CommonMargin16)).build());
    }

    public static final boolean initCarousel$lambda$1(AbsStoryCarouselView absStoryCarouselView, View view, MotionEvent motionEvent) {
        return absStoryCarouselView.getBinding().storyWrapperContainer.dispatchTouchEvent(motionEvent) || absStoryCarouselView.handleTouchEvent(motionEvent);
    }

    public final void setNestedScrollViewFillViewport(boolean isFillViewport) {
        getBinding().storyWrapperContainerNestedScrollView.setFillViewport(isFillViewport);
    }

    public static /* synthetic */ void setCustomBG$default(AbsStoryCarouselView absStoryCarouselView, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomBG");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        absStoryCarouselView.setCustomBG(num);
    }

    public final void setCustomBG(Integer res) {
        Unit unit;
        if (res != null) {
            int intValue = res.intValue();
            ShapeableImageView bottomSheetBG = getBinding().bottomSheetBG;
            Intrinsics.checkNotNullExpressionValue(bottomSheetBG, "bottomSheetBG");
            bottomSheetBG.setVisibility(0);
            getBinding().bottomSheetBG.setBackgroundResource(com.moneyfarm.designSystem.R.color.SpaceTertiaryRegular);
            ShapeableImageView bottomSheetAsset = getBinding().bottomSheetAsset;
            Intrinsics.checkNotNullExpressionValue(bottomSheetAsset, "bottomSheetAsset");
            bottomSheetAsset.setVisibility(0);
            getBinding().bottomSheetAsset.setImageResource(intValue);
            getBinding().bottomSheetAsset.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            if (ContextCompat.getDrawable(getBinding().bottomSheetAsset.getContext(), res.intValue()) != null) {
                Matrix imageMatrix = getBinding().bottomSheetAsset.getImageMatrix();
                imageMatrix.reset();
                imageMatrix.postTranslate((getResources().getDisplayMetrics().widthPixels - r7.getIntrinsicWidth()) / 2.0f, 0.0f);
                getBinding().bottomSheetAsset.setImageMatrix(imageMatrix);
                getBinding().bottomSheetAsset.invalidate();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        ShapeableImageView bottomSheetBG2 = getBinding().bottomSheetBG;
        Intrinsics.checkNotNullExpressionValue(bottomSheetBG2, "bottomSheetBG");
        bottomSheetBG2.setVisibility(8);
        ShapeableImageView bottomSheetAsset2 = getBinding().bottomSheetAsset;
        Intrinsics.checkNotNullExpressionValue(bottomSheetAsset2, "bottomSheetAsset");
        bottomSheetAsset2.setVisibility(8);
    }

    public static /* synthetic */ void setCustomBGColor$default(AbsStoryCarouselView absStoryCarouselView, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomBGColor");
        }
        if ((i & 1) != 0) {
            num = null;
        }
        absStoryCarouselView.setCustomBGColor(num);
    }

    public final void setCustomBGColor(Integer res) {
        boolean z;
        ShapeableImageView bottomSheetBG = getBinding().bottomSheetBG;
        Intrinsics.checkNotNullExpressionValue(bottomSheetBG, "bottomSheetBG");
        ShapeableImageView shapeableImageView = bottomSheetBG;
        if (res != null) {
            getBinding().bottomSheetBG.setBackgroundResource(res.intValue());
            z = true;
        } else {
            z = false;
        }
        shapeableImageView.setVisibility(z ? 0 : 8);
        ShapeableImageView bottomSheetAsset = getBinding().bottomSheetAsset;
        Intrinsics.checkNotNullExpressionValue(bottomSheetAsset, "bottomSheetAsset");
        bottomSheetAsset.setVisibility(8);
    }

    public final AbsStoryCarouselView<StoryModel> setStoryCarouselTracking(IStoryCarouselTracking storyCarouselTracking) {
        Intrinsics.checkNotNullParameter(storyCarouselTracking, "storyCarouselTracking");
        this.mStoryCarouselTracking = storyCarouselTracking;
        return this;
    }

    public final AbsStoryCarouselView<StoryModel> setFragmentManager(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.mFragmentManager = fragmentManager;
        return this;
    }

    public static /* synthetic */ void notifyStorySetChanged$default(AbsStoryCarouselView absStoryCarouselView, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifyStorySetChanged");
        }
        if ((i2 & 1) != 0) {
            i = 0;
        }
        absStoryCarouselView.notifyStorySetChanged(i);
    }

    public final void notifyStorySetChanged(int initialPosition) {
        setCurrentPosition(initialPosition);
        showHint();
    }

    public final AbsStoryCarouselView<StoryModel> setOnCloseListener(final Function1<? super AbsStoryCarouselView<StoryModel>, Unit> onCloseListener) {
        if (onCloseListener != null) {
            ImageView storyCloseButton = getBinding().storyCloseButton;
            Intrinsics.checkNotNullExpressionValue(storyCloseButton, "storyCloseButton");
            storyCloseButton.setVisibility(0);
            getBinding().storyCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    Function1.this.invoke(this);
                }
            });
            return this;
        }
        ImageView storyCloseButton2 = getBinding().storyCloseButton;
        Intrinsics.checkNotNullExpressionValue(storyCloseButton2, "storyCloseButton");
        storyCloseButton2.setVisibility(8);
        return this;
    }

    /* renamed from: getStoryPosition, reason: from getter */
    public final int getMCurrentPositionItem() {
        return this.mCurrentPositionItem;
    }

    private final void setCurrentPosition(int position) {
        int mCurrentPositionItem = getMCurrentPositionItem();
        if (position < 0) {
            position = 0;
        } else if (position >= getStoriesCount()) {
            position = getStoriesCount() - 1;
        }
        this.mCurrentPositionItem = position;
        if (getMCurrentPositionItem() != mCurrentPositionItem) {
            onRenderIndicators();
            onBindStoryView(getMCurrentPositionItem());
            IStoryCarouselTracking iStoryCarouselTracking = this.mStoryCarouselTracking;
            if (iStoryCarouselTracking != null) {
                iStoryCarouselTracking.onStoryStepChange(getStoryId(), mCurrentPositionItem, getMCurrentPositionItem());
            }
        }
    }

    private final void goBackward() {
        moveBetweenSteps(Step.MinusOne);
    }

    private final void goForward() {
        moveBetweenSteps(Step.PlusOne);
    }

    private final void moveBetweenSteps(Step r2) {
        setCurrentPosition(getMCurrentPositionItem() + r2.getValue());
    }

    private final void onRenderIndicators() {
        getBinding().storyStateIndicator.removeAllViews();
        Iterator<Integer> it = RangesKt.until(0, getStoriesCount()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadii(new float[]{2.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.0f, 2.0f});
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            gradientDrawable.setColor(DSExtensionsKt.tokenToColor(context, nextInt <= getMCurrentPositionItem() ? com.moneyfarm.designSystem.R.color.AccentBasePrimaryRegular : com.moneyfarm.designSystem.R.color.InterfaceNeutralLight));
            View view = new View(getContext());
            view.setLayoutParams(new LinearLayout.LayoutParams(-1, getResources().getDimensionPixelSize(R.dimen.CommonMargin2), 1.0f));
            view.setBackground(gradientDrawable);
            getBinding().storyStateIndicator.addView(view);
        }
    }

    protected final ConstraintLayout getStoryMainContainer() {
        ConstraintLayout storyMainContainer = getBinding().storyMainContainer;
        Intrinsics.checkNotNullExpressionValue(storyMainContainer, "storyMainContainer");
        return storyMainContainer;
    }

    private final boolean handleTouchEvent(MotionEvent ev) {
        Integer valueOf = ev != null ? Integer.valueOf(ev.getActionMasked()) : null;
        if (valueOf != null && valueOf.intValue() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.xActionDown = ev.getX();
        } else if (valueOf != null && valueOf.intValue() == 1) {
            float x = ev.getX();
            if (Math.abs(x - this.xActionDown) <= 150.0f) {
                double measuredWidth = getMeasuredWidth() * 0.5d;
                double d = x;
                if (0.0d > d || d > measuredWidth) {
                    double measuredWidth2 = getMeasuredWidth() * 0.5d;
                    double measuredWidth3 = getMeasuredWidth();
                    if (measuredWidth2 <= d && d <= measuredWidth3) {
                        goForward();
                    }
                } else {
                    goBackward();
                }
            } else if (x > this.xActionDown) {
                goForward();
            } else {
                goBackward();
            }
            getParent().requestDisallowInterceptTouchEvent(false);
        } else if (valueOf != null && valueOf.intValue() == 3) {
            getParent().requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    private final void showHint() {
        if (getPreferencesManager().shouldShowStoryHint()) {
            final UiComponentBottomSheetStoryHintBinding inflate = UiComponentBottomSheetStoryHintBinding.inflate(LayoutInflater.from(getContext()), getBinding().overlayContainer, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            inflate.getRoot().setAlpha(0.0f);
            inflate.leftLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17172getStoryHintTapPreviousJxLJQgU(), new MfSParam[0]));
            inflate.rightLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17171getStoryHintTapNextJxLJQgU(), new MfSParam[0]));
            inflate.getRoot().setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda2
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean showHint$lambda$14;
                    showHint$lambda$14 = AbsStoryCarouselView.showHint$lambda$14(UiComponentBottomSheetStoryHintBinding.this, this, view, motionEvent);
                    return showHint$lambda$14;
                }
            });
            getBinding().overlayContainer.addView(inflate.getRoot());
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            ofFloat.setDuration(250L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AbsStoryCarouselView.showHint$lambda$16$lambda$15(UiComponentBottomSheetStoryHintBinding.this, valueAnimator);
                }
            });
            ofFloat.start();
        }
    }

    public static final boolean showHint$lambda$14(final UiComponentBottomSheetStoryHintBinding uiComponentBottomSheetStoryHintBinding, final AbsStoryCarouselView absStoryCarouselView, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            uiComponentBottomSheetStoryHintBinding.getRoot().getParent().requestDisallowInterceptTouchEvent(true);
        } else if (action == 1) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            ofFloat.setDuration(150L);
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda4
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AbsStoryCarouselView.showHint$lambda$14$lambda$13$lambda$11(UiComponentBottomSheetStoryHintBinding.this, valueAnimator);
                }
            });
            Intrinsics.checkNotNull(ofFloat);
            ofFloat.addListener(new Animator.AnimatorListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$showHint$lambda$14$lambda$13$$inlined$doOnEnd$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    UiComponentBottomSheetStoryBinding binding;
                    PreferencesManager preferencesManager;
                    ViewParent parent = UiComponentBottomSheetStoryHintBinding.this.getRoot().getParent();
                    if (parent != null) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    }
                    binding = absStoryCarouselView.getBinding();
                    binding.overlayContainer.removeView(UiComponentBottomSheetStoryHintBinding.this.getRoot());
                    preferencesManager = absStoryCarouselView.getPreferencesManager();
                    preferencesManager.setStoryHintDismissed();
                }
            });
            ofFloat.start();
        } else if (action == 3) {
            uiComponentBottomSheetStoryHintBinding.getRoot().getParent().requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    public static final void showHint$lambda$14$lambda$13$lambda$11(UiComponentBottomSheetStoryHintBinding uiComponentBottomSheetStoryHintBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RelativeLayout root = uiComponentBottomSheetStoryHintBinding.getRoot();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        root.setAlpha(((Float) animatedValue).floatValue());
    }

    public static final void showHint$lambda$16$lambda$15(UiComponentBottomSheetStoryHintBinding uiComponentBottomSheetStoryHintBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RelativeLayout root = uiComponentBottomSheetStoryHintBinding.getRoot();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        root.setAlpha(((Float) animatedValue).floatValue());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setupCtas$default(AbsStoryCarouselView absStoryCarouselView, String str, Function1 function1, String str2, Function1 function12, int i, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setupCtas");
        }
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            function12 = null;
        }
        if ((i2 & 16) != 0) {
            i = 0;
        }
        absStoryCarouselView.setupCtas(str, function1, str2, function12, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void setupCtas(String ctaLabel, final Function1<? super AbsStoryCarouselView<StoryModel>, Unit> ctaFunction, String secondaryCtaLabel, final Function1<? super AbsStoryCarouselView<StoryModel>, Unit> secondaryCtaFunction, int ctaContainerBackground) {
        boolean z;
        ButtonSimple buttonSimple = getBinding().storyCallToAction;
        if (ctaFunction != null) {
            ButtonSimple.setText$default(buttonSimple, ctaLabel, false, 2, null);
            buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbsStoryCarouselView.setupCtas$lambda$20$lambda$18$lambda$17(Function1.this, this, view);
                }
            });
            Intrinsics.checkNotNull(buttonSimple);
            buttonSimple.setVisibility(0);
        } else {
            buttonSimple.setOnClickListener(null);
            Intrinsics.checkNotNull(buttonSimple);
            buttonSimple.setVisibility(8);
        }
        ButtonSimple buttonSimple2 = getBinding().storyCallToActionSecondary;
        if (secondaryCtaFunction != null) {
            buttonSimple2.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            ButtonSimple.setText$default(buttonSimple2, secondaryCtaLabel, false, 2, null);
            buttonSimple2.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.carousel.AbsStoryCarouselView$$ExternalSyntheticLambda7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AbsStoryCarouselView.setupCtas$lambda$24$lambda$22$lambda$21(Function1.this, this, view);
                }
            });
            Intrinsics.checkNotNull(buttonSimple2);
            buttonSimple2.setVisibility(0);
        } else {
            buttonSimple2.setOnClickListener(null);
            Intrinsics.checkNotNull(buttonSimple2);
            buttonSimple2.setVisibility(8);
        }
        LinearLayout linearLayout = getBinding().viewCtaContainer;
        Intrinsics.checkNotNull(linearLayout);
        LinearLayout linearLayout2 = linearLayout;
        ButtonSimple storyCallToAction = getBinding().storyCallToAction;
        Intrinsics.checkNotNullExpressionValue(storyCallToAction, "storyCallToAction");
        if (storyCallToAction.getVisibility() != 0) {
            ButtonSimple storyCallToActionSecondary = getBinding().storyCallToActionSecondary;
            Intrinsics.checkNotNullExpressionValue(storyCallToActionSecondary, "storyCallToActionSecondary");
            if (storyCallToActionSecondary.getVisibility() != 0) {
                z = false;
                linearLayout2.setVisibility(z ? 0 : 8);
            }
        }
        linearLayout.setBackgroundResource(ctaContainerBackground);
        z = true;
        linearLayout2.setVisibility(z ? 0 : 8);
    }

    public static final void setupCtas$lambda$20$lambda$18$lambda$17(Function1 function1, AbsStoryCarouselView absStoryCarouselView, View view) {
        function1.invoke(absStoryCarouselView);
        IStoryCarouselTracking iStoryCarouselTracking = absStoryCarouselView.mStoryCarouselTracking;
        if (iStoryCarouselTracking != null) {
            iStoryCarouselTracking.onTrackingCtaPress(absStoryCarouselView.getStoryId(), "primary");
        }
    }

    public static final void setupCtas$lambda$24$lambda$22$lambda$21(Function1 function1, AbsStoryCarouselView absStoryCarouselView, View view) {
        function1.invoke(absStoryCarouselView);
        IStoryCarouselTracking iStoryCarouselTracking = absStoryCarouselView.mStoryCarouselTracking;
        if (iStoryCarouselTracking != null) {
            iStoryCarouselTracking.onTrackingCtaPress(absStoryCarouselView.getStoryId(), "secondary");
        }
    }

    /* compiled from: AbsStoryCarouselView.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001:\u0003\u000e\u000f\u0010B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView;", "", "resource", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;", "bindingCallback", "Lkotlin/Function1;", "Landroid/view/View;", "", "<init>", "(Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;Lkotlin/jvm/functions/Function1;)V", "getResource", "()Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;", "getBindingCallback", "()Lkotlin/jvm/functions/Function1;", "Resource", "CustomLayout", "CustomView", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class CustomView {
        public static final int $stable = 0;
        private final Function1<View, Unit> bindingCallback;
        private final Resource resource;

        /* compiled from: AbsStoryCarouselView.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;", "", "<init>", "()V", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$CustomLayout;", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$CustomView;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static abstract class Resource {
            public static final int $stable = 0;

            public /* synthetic */ Resource(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Resource() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public CustomView(Resource resource, Function1<? super View, Unit> function1) {
            Intrinsics.checkNotNullParameter(resource, "resource");
            this.resource = resource;
            this.bindingCallback = function1;
        }

        public /* synthetic */ CustomView(Resource resource, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(resource, (i & 2) != 0 ? null : function1);
        }

        public final Function1<View, Unit> getBindingCallback() {
            return this.bindingCallback;
        }

        public final Resource getResource() {
            return this.resource;
        }

        /* compiled from: AbsStoryCarouselView.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$CustomLayout;", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;", "layoutRes", "", "<init>", "(I)V", "getLayoutRes", "()I", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class CustomLayout extends Resource {
            public static final int $stable = 0;
            private final int layoutRes;

            public static /* synthetic */ CustomLayout copy$default(CustomLayout customLayout, int i, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = customLayout.layoutRes;
                }
                return customLayout.copy(i);
            }

            /* renamed from: component1, reason: from getter */
            public final int getLayoutRes() {
                return this.layoutRes;
            }

            public final CustomLayout copy(int layoutRes) {
                return new CustomLayout(layoutRes);
            }

            public boolean equals(Object r4) {
                if (this == r4) {
                    return true;
                }
                return (r4 instanceof CustomLayout) && this.layoutRes == ((CustomLayout) r4).layoutRes;
            }

            public int hashCode() {
                return Integer.hashCode(this.layoutRes);
            }

            public String toString() {
                return "CustomLayout(layoutRes=" + this.layoutRes + ")";
            }

            public CustomLayout(int i) {
                super(null);
                this.layoutRes = i;
            }

            public final int getLayoutRes() {
                return this.layoutRes;
            }
        }

        /* compiled from: AbsStoryCarouselView.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$CustomView;", "Lcom/moneyfarm/ui/carousel/AbsStoryCarouselView$CustomView$Resource;", "inflateView", "Lkotlin/Function1;", "Landroid/content/Context;", "Landroid/view/View;", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "getInflateView", "()Lkotlin/jvm/functions/Function1;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.ui.carousel.AbsStoryCarouselView$CustomView$CustomView */
        /* loaded from: classes11.dex */
        public static final /* data */ class C0331CustomView extends Resource {
            public static final int $stable = 0;
            private final Function1<Context, View> inflateView;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ C0331CustomView copy$default(C0331CustomView c0331CustomView, Function1 function1, int i, Object obj) {
                if ((i & 1) != 0) {
                    function1 = c0331CustomView.inflateView;
                }
                return c0331CustomView.copy(function1);
            }

            public final Function1<Context, View> component1() {
                return this.inflateView;
            }

            public final C0331CustomView copy(Function1<? super Context, ? extends View> inflateView) {
                Intrinsics.checkNotNullParameter(inflateView, "inflateView");
                return new C0331CustomView(inflateView);
            }

            public boolean equals(Object r4) {
                if (this == r4) {
                    return true;
                }
                return (r4 instanceof C0331CustomView) && Intrinsics.areEqual(this.inflateView, ((C0331CustomView) r4).inflateView);
            }

            public int hashCode() {
                return this.inflateView.hashCode();
            }

            public String toString() {
                return "CustomView(inflateView=" + this.inflateView + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0331CustomView(Function1<? super Context, ? extends View> inflateView) {
                super(null);
                Intrinsics.checkNotNullParameter(inflateView, "inflateView");
                this.inflateView = inflateView;
            }

            public final Function1<Context, View> getInflateView() {
                return this.inflateView;
            }
        }
    }

    public final void inflateCustomView(FrameLayout frameLayout, CustomView customView) {
        View invoke;
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        frameLayout.removeAllViews();
        if (customView != null) {
            CustomView.Resource resource = customView.getResource();
            if (resource instanceof CustomView.CustomLayout) {
                invoke = LayoutInflater.from(frameLayout.getContext()).inflate(((CustomView.CustomLayout) customView.getResource()).getLayoutRes(), (ViewGroup) frameLayout, false);
            } else {
                if (!(resource instanceof CustomView.C0331CustomView)) {
                    throw new NoWhenBranchMatchedException();
                }
                Function1<Context, View> inflateView = ((CustomView.C0331CustomView) customView.getResource()).getInflateView();
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                invoke = inflateView.invoke(context);
            }
            frameLayout.addView(invoke);
            Function1<View, Unit> bindingCallback = customView.getBindingCallback();
            if (bindingCallback != null) {
                Intrinsics.checkNotNull(invoke);
                bindingCallback.invoke(invoke);
            }
        }
    }
}
