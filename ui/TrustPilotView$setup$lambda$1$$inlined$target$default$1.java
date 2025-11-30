package com.moneyfarm.ui;

import android.content.res.Resources;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import coil3.Image;
import coil3.Image_androidKt;
import coil3.target.Target;
import com.moneyfarm.databinding.UiComponentTrustpilotBinding;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageRequest.kt */
@Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0005H\u0016¨\u0006\n¸\u0006\u0000"}, d2 = {"coil3/request/ImageRequest$Builder$target$4", "Lcoil3/target/Target;", "onStart", "", "placeholder", "Lcoil3/Image;", "onError", "error", "onSuccess", OnfidoLauncher.KEY_RESULT, "coil-core_release"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TrustPilotView$setup$lambda$1$$inlined$target$default$1 implements Target {
    final /* synthetic */ ImageView $this_apply$inlined;
    final /* synthetic */ TrustPilotView this$0;

    @Override // coil3.target.Target
    public void onError(Image error) {
    }

    @Override // coil3.target.Target
    public void onStart(Image placeholder) {
    }

    public TrustPilotView$setup$lambda$1$$inlined$target$default$1(ImageView imageView, TrustPilotView trustPilotView) {
        this.$this_apply$inlined = imageView;
        this.this$0 = trustPilotView;
    }

    @Override // coil3.target.Target
    public void onSuccess(Image result) {
        UiComponentTrustpilotBinding uiComponentTrustpilotBinding;
        UiComponentTrustpilotBinding uiComponentTrustpilotBinding2;
        ImageView imageView = this.$this_apply$inlined;
        Resources resources = imageView.getContext().getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        imageView.setImageDrawable(Image_androidKt.asDrawable(result, resources));
        uiComponentTrustpilotBinding = this.this$0.binding;
        ImageView trustPilotLogo = uiComponentTrustpilotBinding.trustPilotLogo;
        Intrinsics.checkNotNullExpressionValue(trustPilotLogo, "trustPilotLogo");
        trustPilotLogo.setVisibility(0);
        uiComponentTrustpilotBinding2 = this.this$0.binding;
        ImageView trustPilotRating = uiComponentTrustpilotBinding2.trustPilotRating;
        Intrinsics.checkNotNullExpressionValue(trustPilotRating, "trustPilotRating");
        trustPilotRating.setVisibility(0);
    }
}
