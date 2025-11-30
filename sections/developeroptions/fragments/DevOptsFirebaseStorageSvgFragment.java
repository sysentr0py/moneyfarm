package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import coil3.Image;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequests_androidKt;
import coil3.request.SuccessResult;
import coil3.size.Size;
import coil3.target.Target;
import com.moneyfarm.R;
import com.moneyfarm.ds.components.NotificationView;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DevOptsFirebaseStorageSvgFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageSvgFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "imageView", "Landroid/widget/ImageView;", "getImageView", "()Landroid/widget/ImageView;", "imageView$delegate", "Lkotlin/Lazy;", "alertView", "Lcom/moneyfarm/ds/components/NotificationView;", "getAlertView", "()Lcom/moneyfarm/ds/components/NotificationView;", "alertView$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "defaultLayoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsFirebaseStorageSvgFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: imageView$delegate, reason: from kotlin metadata */
    private final Lazy imageView = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageSvgFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ImageView imageView_delegate$lambda$1;
            imageView_delegate$lambda$1 = DevOptsFirebaseStorageSvgFragment.imageView_delegate$lambda$1(DevOptsFirebaseStorageSvgFragment.this);
            return imageView_delegate$lambda$1;
        }
    });

    /* renamed from: alertView$delegate, reason: from kotlin metadata */
    private final Lazy alertView = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageSvgFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            NotificationView alertView_delegate$lambda$3;
            alertView_delegate$lambda$3 = DevOptsFirebaseStorageSvgFragment.alertView_delegate$lambda$3(DevOptsFirebaseStorageSvgFragment.this);
            return alertView_delegate$lambda$3;
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getImageView() {
        return (ImageView) this.imageView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView imageView_delegate$lambda$1(DevOptsFirebaseStorageSvgFragment devOptsFirebaseStorageSvgFragment) {
        ImageView imageView = new ImageView(devOptsFirebaseStorageSvgFragment.requireContext());
        imageView.setVisibility(8);
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NotificationView getAlertView() {
        return (NotificationView) this.alertView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationView alertView_delegate$lambda$3(DevOptsFirebaseStorageSvgFragment devOptsFirebaseStorageSvgFragment) {
        Context requireContext = devOptsFirebaseStorageSvgFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        NotificationView notificationView = new NotificationView(requireContext, null, 0, 6, null);
        notificationView.setLayoutParams(devOptsFirebaseStorageSvgFragment.defaultLayoutParams());
        int i = R.dimen.CommonMargin16;
        int i2 = R.dimen.CommonMargin16;
        isNotAttached.setupMargins$default(notificationView, Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(i2), null, 8, null);
        notificationView.setVisibility(8);
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText("SVG not valid");
        return notificationView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getImageView().setLayoutParams(defaultLayoutParams());
        return DeveloperOptionsActivity.INSTANCE.setupView(this, DeveloperOptionsActivity.Mode.SvgViewer, inflater, container, getImageView(), getAlertView());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        final float f = view.getResources().getDisplayMetrics().density;
        final int i = view.getResources().getDisplayMetrics().widthPixels;
        FragmentActivity activity = getActivity();
        final String str = ((activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL)) + "&workaround=.svg";
        Context context = getImageView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ImageLoader imageLoader = SingletonImageLoader.get(context);
        Context context2 = getImageView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        imageLoader.enqueue(new ImageRequest.Builder(context2).data(str).size(Size.ORIGINAL).target(new Target() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageSvgFragment$onViewCreated$$inlined$target$default$1
            @Override // coil3.target.Target
            public void onError(Image error) {
            }

            @Override // coil3.target.Target
            public void onStart(Image placeholder) {
            }

            @Override // coil3.target.Target
            public void onSuccess(Image result) {
                ImageView imageView;
                ImageView imageView2;
                ImageView imageView3;
                final int min = Math.min(i, (int) (result.getWidth() * f));
                final int height = (int) (result.getHeight() * (min / result.getWidth()));
                imageView = this.getImageView();
                Context context3 = imageView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                ImageLoader imageLoader2 = SingletonImageLoader.get(context3);
                imageView2 = this.getImageView();
                Context context4 = imageView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                ImageRequest.Builder size = new ImageRequest.Builder(context4).data(str).size(min, height);
                imageView3 = this.getImageView();
                ImageRequest.Builder target = ImageRequests_androidKt.target(size, imageView3);
                final DevOptsFirebaseStorageSvgFragment devOptsFirebaseStorageSvgFragment = this;
                imageLoader2.enqueue(target.listener(new ImageRequest.Listener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageSvgFragment$onViewCreated$1$1
                    @Override // coil3.request.ImageRequest.Listener
                    public void onCancel(ImageRequest imageRequest) {
                        super.onCancel(imageRequest);
                    }

                    @Override // coil3.request.ImageRequest.Listener
                    public void onStart(ImageRequest imageRequest) {
                        super.onStart(imageRequest);
                    }

                    @Override // coil3.request.ImageRequest.Listener
                    public void onSuccess(ImageRequest request, SuccessResult result2) {
                        ImageView imageView4;
                        ImageView imageView5;
                        ImageView imageView6;
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(result2, "result");
                        super.onSuccess(request, result2);
                        imageView4 = DevOptsFirebaseStorageSvgFragment.this.getImageView();
                        ViewGroup.LayoutParams layoutParams = imageView4.getLayoutParams();
                        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                        if (marginLayoutParams != null) {
                            int i2 = min;
                            int i3 = height;
                            marginLayoutParams.width = i2;
                            marginLayoutParams.height = i3;
                        }
                        imageView5 = DevOptsFirebaseStorageSvgFragment.this.getImageView();
                        imageView5.invalidate();
                        imageView6 = DevOptsFirebaseStorageSvgFragment.this.getImageView();
                        imageView6.setVisibility(0);
                    }

                    @Override // coil3.request.ImageRequest.Listener
                    public void onError(ImageRequest request, ErrorResult result2) {
                        NotificationView alertView;
                        Intrinsics.checkNotNullParameter(request, "request");
                        Intrinsics.checkNotNullParameter(result2, "result");
                        super.onError(request, result2);
                        alertView = DevOptsFirebaseStorageSvgFragment.this.getAlertView();
                        alertView.setVisibility(0);
                    }
                }).build());
            }
        }).build());
    }

    private final ViewGroup.MarginLayoutParams defaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }
}
