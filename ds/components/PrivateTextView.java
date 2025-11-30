package com.moneyfarm.ds.components;

import android.content.Context;
import android.graphics.BlurMaskFilter;
import android.text.TextPaint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import com.moneyfarm.ds.PrivateModeDelegate;
import com.rudderstack.android.sdk.core.ReportManager;
import io.sentry.Session;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: PrivateTextView.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0011J\u0006\u0010\u001c\u001a\u00020\u001aJ\b\u0010\u001d\u001a\u00020\u001aH\u0014J\b\u0010\u001e\u001a\u00020\u001aH\u0014J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020 H\u0014J\b\u0010\"\u001a\u00020 H\u0014J\b\u0010#\u001a\u00020 H\u0014J\b\u0010$\u001a\u00020\u001aH\u0002R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0011@BX\u0082\u000e¢\u0006\b\n\u0000\"\u0004\b\u0013\u0010\u0014R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/ds/components/PrivateTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "privateModeDelegate", "Lcom/moneyfarm/ds/PrivateModeDelegate;", "getPrivateModeDelegate", "()Lcom/moneyfarm/ds/PrivateModeDelegate;", "privateModeDelegate$delegate", "Lkotlin/Lazy;", "value", "", "isBlurEnabled", "setBlurEnabled", "(Z)V", "collectorJob", "Lkotlinx/coroutines/Job;", "privateModeOverrideFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "setPrivateModeOverride", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "clearPrivateModeOverride", "onAttachedToWindow", "onDetachedFromWindow", "getLeftFadingEdgeStrength", "", "getRightFadingEdgeStrength", "getTopFadingEdgeStrength", "getBottomFadingEdgeStrength", "updateBlurState", "designSystem_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class PrivateTextView extends AppCompatTextView {
    public static final int $stable = 8;
    private Job collectorJob;
    private boolean isBlurEnabled;

    /* renamed from: privateModeDelegate$delegate, reason: from kotlin metadata */
    private final Lazy privateModeDelegate;
    private final MutableStateFlow<Boolean> privateModeOverrideFlow;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivateTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PrivateTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrivateTextView(final Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.privateModeDelegate = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.ds.components.PrivateTextView$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                PrivateModeDelegate privateModeDelegate_delegate$lambda$0;
                privateModeDelegate_delegate$lambda$0 = PrivateTextView.privateModeDelegate_delegate$lambda$0(context);
                return privateModeDelegate_delegate$lambda$0;
            }
        });
        this.privateModeOverrideFlow = StateFlowKt.MutableStateFlow(null);
    }

    public /* synthetic */ PrivateTextView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PrivateModeDelegate getPrivateModeDelegate() {
        return (PrivateModeDelegate) this.privateModeDelegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PrivateModeDelegate privateModeDelegate_delegate$lambda$0(Context context) {
        return PrivateModeDelegate.INSTANCE.fromContext(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setBlurEnabled(boolean z) {
        if (z != this.isBlurEnabled) {
            this.isBlurEnabled = z;
            updateBlurState();
        }
    }

    public final void setPrivateModeOverride(boolean enabled) {
        this.privateModeOverrideFlow.setValue(Boolean.valueOf(enabled));
    }

    public final void clearPrivateModeOverride() {
        this.privateModeOverrideFlow.setValue(null);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        Job launch$default;
        super.onAttachedToWindow();
        if (isInEditMode()) {
            return;
        }
        LifecycleOwner lifecycleOwner = ViewTreeLifecycleOwner.get(this);
        if (lifecycleOwner != null) {
            launch$default = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(lifecycleOwner), null, null, new PrivateTextView$onAttachedToWindow$1(lifecycleOwner, this, null), 3, null);
            this.collectorJob = launch$default;
            return;
        }
        throw new IllegalArgumentException("No LifecycleOwner was found in the view tree!".toString());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void onDetachedFromWindow() {
        Job job = this.collectorJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.collectorJob = null;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.TextView, android.view.View
    protected float getLeftFadingEdgeStrength() {
        return this.isBlurEnabled ? 1.0f : 0.0f;
    }

    @Override // android.widget.TextView, android.view.View
    protected float getRightFadingEdgeStrength() {
        return this.isBlurEnabled ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        return this.isBlurEnabled ? 1.0f : 0.0f;
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        return this.isBlurEnabled ? 1.0f : 0.0f;
    }

    private final void updateBlurState() {
        BlurMaskFilter blurMaskFilter;
        TextPaint paint = getPaint();
        if (this.isBlurEnabled) {
            setHorizontalFadingEdgeEnabled(true);
            setVerticalFadingEdgeEnabled(true);
            setFadingEdgeLength((int) (getTextSize() * 0.5f));
            blurMaskFilter = new BlurMaskFilter(getTextSize() * 0.4f, BlurMaskFilter.Blur.NORMAL);
        } else {
            setHorizontalFadingEdgeEnabled(false);
            setVerticalFadingEdgeEnabled(false);
            setFadingEdgeLength(0);
            blurMaskFilter = null;
        }
        paint.setMaskFilter(blurMaskFilter);
    }
}
