package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieOnCompositionLoadedListener;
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

/* compiled from: DevOptsFirebaseStorageLottieFragment.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageLottieFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "lottieView", "Lcom/airbnb/lottie/LottieAnimationView;", "getLottieView", "()Lcom/airbnb/lottie/LottieAnimationView;", "lottieView$delegate", "Lkotlin/Lazy;", "alertView", "Lcom/moneyfarm/ds/components/NotificationView;", "getAlertView", "()Lcom/moneyfarm/ds/components/NotificationView;", "alertView$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "defaultLayoutParams", "Landroid/view/ViewGroup$MarginLayoutParams;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsFirebaseStorageLottieFragment extends Fragment {
    public static final int $stable = 8;

    /* renamed from: lottieView$delegate, reason: from kotlin metadata */
    private final Lazy lottieView = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageLottieFragment$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            LottieAnimationView lottieView_delegate$lambda$0;
            lottieView_delegate$lambda$0 = DevOptsFirebaseStorageLottieFragment.lottieView_delegate$lambda$0(DevOptsFirebaseStorageLottieFragment.this);
            return lottieView_delegate$lambda$0;
        }
    });

    /* renamed from: alertView$delegate, reason: from kotlin metadata */
    private final Lazy alertView = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageLottieFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            NotificationView alertView_delegate$lambda$2;
            alertView_delegate$lambda$2 = DevOptsFirebaseStorageLottieFragment.alertView_delegate$lambda$2(DevOptsFirebaseStorageLottieFragment.this);
            return alertView_delegate$lambda$2;
        }
    });

    private final LottieAnimationView getLottieView() {
        return (LottieAnimationView) this.lottieView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LottieAnimationView lottieView_delegate$lambda$0(DevOptsFirebaseStorageLottieFragment devOptsFirebaseStorageLottieFragment) {
        return new LottieAnimationView(devOptsFirebaseStorageLottieFragment.requireContext());
    }

    private final NotificationView getAlertView() {
        return (NotificationView) this.alertView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final NotificationView alertView_delegate$lambda$2(DevOptsFirebaseStorageLottieFragment devOptsFirebaseStorageLottieFragment) {
        Context requireContext = devOptsFirebaseStorageLottieFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        NotificationView notificationView = new NotificationView(requireContext, null, 0, 6, null);
        notificationView.setLayoutParams(devOptsFirebaseStorageLottieFragment.defaultLayoutParams());
        int i = R.dimen.CommonMargin16;
        int i2 = R.dimen.CommonMargin16;
        isNotAttached.setupMargins$default(notificationView, Integer.valueOf(i), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(i2), null, 8, null);
        notificationView.setVisibility(8);
        NotificationView.setStyle$default(notificationView, NotificationType.Error.INSTANCE, false, false, 6, null);
        notificationView.setText("Lottie animation not valid");
        return notificationView;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        getLottieView().setLayoutParams(defaultLayoutParams());
        return DeveloperOptionsActivity.INSTANCE.setupView(this, DeveloperOptionsActivity.Mode.LottieViewer, inflater, container, getLottieView(), getAlertView());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        String stringExtra = (activity == null || (intent = activity.getIntent()) == null) ? null : intent.getStringExtra(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL);
        final LottieAnimationView lottieView = getLottieView();
        lottieView.setFailureListener(new LottieListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageLottieFragment$$ExternalSyntheticLambda2
            @Override // com.airbnb.lottie.LottieListener
            public final void onResult(Object obj) {
                DevOptsFirebaseStorageLottieFragment.onViewCreated$lambda$6$lambda$4(DevOptsFirebaseStorageLottieFragment.this, (Throwable) obj);
            }
        });
        lottieView.addLottieOnCompositionLoadedListener(new LottieOnCompositionLoadedListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageLottieFragment$$ExternalSyntheticLambda3
            @Override // com.airbnb.lottie.LottieOnCompositionLoadedListener
            public final void onCompositionLoaded(LottieComposition lottieComposition) {
                LottieAnimationView.this.playAnimation();
            }
        });
        lottieView.setAnimationFromUrl(stringExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$6$lambda$4(DevOptsFirebaseStorageLottieFragment devOptsFirebaseStorageLottieFragment, Throwable th) {
        devOptsFirebaseStorageLottieFragment.getLottieView().setVisibility(8);
        devOptsFirebaseStorageLottieFragment.getAlertView().setVisibility(0);
    }

    private final ViewGroup.MarginLayoutParams defaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -1);
    }
}
