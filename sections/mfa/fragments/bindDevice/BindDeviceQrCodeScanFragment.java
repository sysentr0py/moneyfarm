package com.moneyfarm.sections.mfa.fragments.bindDevice;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.camera.core.CameraSelector;
import androidx.camera.core.ImageAnalysis;
import androidx.camera.core.Preview;
import androidx.camera.lifecycle.ProcessCameraProvider;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.auth0.android.guardian.sdk.Enrollment;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.mlkit.vision.barcode.BarcodeScanner;
import com.google.mlkit.vision.barcode.BarcodeScannerOptions;
import com.google.mlkit.vision.barcode.BarcodeScanning;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenQrCodeBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.ds.components.models.NotificationType;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.security.SettingsViewModel;
import com.moneyfarm.sections.mfa.QrCodeAnalyzer;
import com.moneyfarm.sections.mfa.fragments.AbsMFAFragment;
import com.moneyfarm.ui.CellNotification;
import com.moneyfarm.ui.HeaderSimple;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BindDeviceQrCodeScanFragment.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 $2\u00020\u0001:\u0001$B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J$\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u001a\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u00172\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010!\u001a\u00020\u001fH\u0002J\b\u0010\"\u001a\u00020\u001fH\u0002J\b\u0010#\u001a\u00020\u001fH\u0016R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/moneyfarm/sections/mfa/fragments/bindDevice/BindDeviceQrCodeScanFragment;", "Lcom/moneyfarm/sections/mfa/fragments/AbsMFAFragment;", "<init>", "()V", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "mCameraExecutor", "Ljava/util/concurrent/ExecutorService;", "getMCameraExecutor", "()Ljava/util/concurrent/ExecutorService;", "mCameraExecutor$delegate", "Lkotlin/Lazy;", "binding", "Lcom/moneyfarm/databinding/ScreenQrCodeBinding;", "guardianEnrollmentObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/auth0/android/guardian/sdk/Enrollment;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "setupUI", "startCamera", "onDestroy", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class BindDeviceQrCodeScanFragment extends AbsMFAFragment {
    private static final long DELAY_BETWEEN_ERROR_AND_SCANNER_START = 1500;
    private static AlertDialog sRequestPermissionAlert;
    private ScreenQrCodeBinding binding;
    private final ActivityResultLauncher<String> requestPermissionLauncher;
    public static final int $stable = 8;

    /* renamed from: mCameraExecutor$delegate, reason: from kotlin metadata */
    private final Lazy mCameraExecutor = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ExecutorService mCameraExecutor_delegate$lambda$0;
            mCameraExecutor_delegate$lambda$0 = BindDeviceQrCodeScanFragment.mCameraExecutor_delegate$lambda$0();
            return mCameraExecutor_delegate$lambda$0;
        }
    });
    private final Observer<LiveDataResult<Enrollment>> guardianEnrollmentObserver = new Observer() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda2
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            BindDeviceQrCodeScanFragment.guardianEnrollmentObserver$lambda$4(BindDeviceQrCodeScanFragment.this, (LiveDataResult) obj);
        }
    };

    public BindDeviceQrCodeScanFragment() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                BindDeviceQrCodeScanFragment.requestPermissionLauncher$lambda$7(BindDeviceQrCodeScanFragment.this, (Boolean) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
    public TrackableScreen getTrackableScreen() {
        return TrackableScreen.MfaEnrollmentQRCode;
    }

    private final ExecutorService getMCameraExecutor() {
        Object value = this.mCameraExecutor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ExecutorService mCameraExecutor_delegate$lambda$0() {
        return Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void guardianEnrollmentObserver$lambda$4(final BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, LiveDataResult it) {
        String m12700smithersCeaDx_A;
        NotificationType.Error error;
        Intrinsics.checkNotNullParameter(it, "it");
        ScreenQrCodeBinding screenQrCodeBinding = bindDeviceQrCodeScanFragment.binding;
        ScreenQrCodeBinding screenQrCodeBinding2 = null;
        if (screenQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenQrCodeBinding = null;
        }
        screenQrCodeBinding.cameraErrorContainer.removeAllViews();
        if (it instanceof LiveDataResult.Loading) {
            ScreenQrCodeBinding screenQrCodeBinding3 = bindDeviceQrCodeScanFragment.binding;
            if (screenQrCodeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenQrCodeBinding2 = screenQrCodeBinding3;
            }
            screenQrCodeBinding2.loading.setRefreshing(true);
            return;
        }
        if (it instanceof LiveDataResult.Success) {
            ScreenQrCodeBinding screenQrCodeBinding4 = bindDeviceQrCodeScanFragment.binding;
            if (screenQrCodeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenQrCodeBinding2 = screenQrCodeBinding4;
            }
            screenQrCodeBinding2.loading.setRefreshing(false);
            bindDeviceQrCodeScanFragment.getParent().finishActivity();
            return;
        }
        if (it instanceof LiveDataResult.Failure) {
            ScreenQrCodeBinding screenQrCodeBinding5 = bindDeviceQrCodeScanFragment.binding;
            if (screenQrCodeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenQrCodeBinding2 = screenQrCodeBinding5;
            }
            screenQrCodeBinding2.loading.setRefreshing(false);
            MfAlertUtils.INSTANCE.showError(bindDeviceQrCodeScanFragment.requireContext(), ((LiveDataResult.Failure) it).getErr());
            return;
        }
        if (!(it instanceof LiveDataResult.ErrorException)) {
            throw new NoWhenBranchMatchedException();
        }
        ScreenQrCodeBinding screenQrCodeBinding6 = bindDeviceQrCodeScanFragment.binding;
        if (screenQrCodeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenQrCodeBinding6 = null;
        }
        screenQrCodeBinding6.loading.setRefreshing(false);
        Throwable err = ((LiveDataResult.ErrorException) it).getErr();
        if (err instanceof SettingsViewModel.InvalidQRCodeException) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14432getMfaScannerErrorQrCodeNotValidJxLJQgU(), new MfSParam[0]);
            error = NotificationType.Warning.INSTANCE;
        } else if (err instanceof SettingsViewModel.UserMismatchException) {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14433getMfaScannerErrorUserMismatchJxLJQgU(), new MfSParam[0]);
            error = NotificationType.Warning.INSTANCE;
        } else {
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14431getMfaScannerErrorEnrollFailureJxLJQgU(), new MfSParam[0]);
            error = NotificationType.Error.INSTANCE;
        }
        ScreenQrCodeBinding screenQrCodeBinding7 = bindDeviceQrCodeScanFragment.binding;
        if (screenQrCodeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenQrCodeBinding2 = screenQrCodeBinding7;
        }
        LinearLayout linearLayout = screenQrCodeBinding2.cameraErrorContainer;
        Context requireContext = bindDeviceQrCodeScanFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        CellNotification cellNotification = new CellNotification(requireContext);
        cellNotification.setText(m12700smithersCeaDx_A);
        cellNotification.setStyle(error);
        linearLayout.addView(cellNotification);
        linearLayout.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                BindDeviceQrCodeScanFragment.this.startCamera();
            }
        }, 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$7(final BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, Boolean isGranted) {
        Intrinsics.checkNotNullParameter(isGranted, "isGranted");
        if (isGranted.booleanValue()) {
            bindDeviceQrCodeScanFragment.startCamera();
            return;
        }
        AlertDialog alertDialog = sRequestPermissionAlert;
        if (alertDialog == null) {
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = bindDeviceQrCodeScanFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            alertDialog = companion.showRationaleForCamera(requireContext);
            if (alertDialog != null) {
                alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda7
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        BindDeviceQrCodeScanFragment.requestPermissionLauncher$lambda$7$lambda$6$lambda$5(BindDeviceQrCodeScanFragment.this, dialogInterface);
                    }
                });
            } else {
                alertDialog = null;
            }
        }
        sRequestPermissionAlert = alertDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$7$lambda$6$lambda$5(BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, DialogInterface dialogInterface) {
        sRequestPermissionAlert = null;
        bindDeviceQrCodeScanFragment.getParent().finishActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ScreenQrCodeBinding inflate = ScreenQrCodeBinding.inflate(inflater, container, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        RelativeLayout root = inflate.getRoot();
        setupUI();
        Intrinsics.checkNotNullExpressionValue(root, "also(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        LiveEvent<LiveDataResult<Enrollment>> guardianEnrollmentLiveEvent = getMSettingsViewModel().getGuardianEnrollmentLiveEvent();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        guardianEnrollmentLiveEvent.observe(viewLifecycleOwner, this.guardianEnrollmentObserver);
        if (sRequestPermissionAlert != null) {
            return;
        }
        view.postDelayed(new Runnable() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                BindDeviceQrCodeScanFragment.onViewCreated$lambda$9(view, this);
            }
        }, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$9(View view, BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment) {
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (companion.canAccessCamera(context)) {
            bindDeviceQrCodeScanFragment.startCamera();
        } else {
            PermissionUtils.INSTANCE.requestPermissionCamera(bindDeviceQrCodeScanFragment.getActivity(), bindDeviceQrCodeScanFragment.requestPermissionLauncher);
        }
    }

    private final void setupUI() {
        ScreenQrCodeBinding screenQrCodeBinding = this.binding;
        ScreenQrCodeBinding screenQrCodeBinding2 = null;
        if (screenQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenQrCodeBinding = null;
        }
        HeaderSimple headerSimple = screenQrCodeBinding.header;
        HeaderSimple.setTitle$default(headerSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14435getMfaScannerHeaderTitleJxLJQgU(), new MfSParam[0]), 0, 2, null);
        headerSimple.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin16));
        HeaderSimple.setCaption$default(headerSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14434getMfaScannerHeaderDescriptionJxLJQgU(), new MfSParam[0]), 0, 2, null);
        ScreenQrCodeBinding screenQrCodeBinding3 = this.binding;
        if (screenQrCodeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            screenQrCodeBinding2 = screenQrCodeBinding3;
        }
        SwipeRefreshLayout swipeRefreshLayout = screenQrCodeBinding2.loading;
        Intrinsics.checkNotNull(swipeRefreshLayout);
        isNotAttached.customize(swipeRefreshLayout);
        swipeRefreshLayout.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startCamera() {
        if (isNotAttached.isNotAttached(this)) {
            return;
        }
        final BarcodeScanner client = BarcodeScanning.getClient(new BarcodeScannerOptions.Builder().setBarcodeFormats(256, new int[0]).build());
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        ProcessCameraProvider.Companion companion = ProcessCameraProvider.INSTANCE;
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        final ListenableFuture<ProcessCameraProvider> companion2 = companion.getInstance(requireContext);
        companion2.addListener(new Runnable() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                BindDeviceQrCodeScanFragment.startCamera$lambda$17$lambda$16(ListenableFuture.this, this, client);
            }
        }, ContextCompat.getMainExecutor(requireContext()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void startCamera$lambda$17$lambda$16(ListenableFuture listenableFuture, final BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, BarcodeScanner barcodeScanner) {
        V v = listenableFuture.get();
        Intrinsics.checkNotNullExpressionValue(v, "get(...)");
        final ProcessCameraProvider processCameraProvider = (ProcessCameraProvider) v;
        Preview build = new Preview.Builder().build();
        ScreenQrCodeBinding screenQrCodeBinding = bindDeviceQrCodeScanFragment.binding;
        if (screenQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenQrCodeBinding = null;
        }
        build.setSurfaceProvider(screenQrCodeBinding.cameraPreview.getSurfaceProvider());
        Intrinsics.checkNotNullExpressionValue(build, "also(...)");
        try {
            processCameraProvider.unbindAll();
            ImageAnalysis build2 = new ImageAnalysis.Builder().setBackpressureStrategy(0).build();
            build2.setAnalyzer(bindDeviceQrCodeScanFragment.getMCameraExecutor(), new QrCodeAnalyzer(barcodeScanner, new Function1() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit startCamera$lambda$17$lambda$16$lambda$15$lambda$14;
                    startCamera$lambda$17$lambda$16$lambda$15$lambda$14 = BindDeviceQrCodeScanFragment.startCamera$lambda$17$lambda$16$lambda$15$lambda$14(BindDeviceQrCodeScanFragment.this, processCameraProvider, (String) obj);
                    return startCamera$lambda$17$lambda$16$lambda$15$lambda$14;
                }
            }));
            Intrinsics.checkNotNullExpressionValue(build2, "also(...)");
            CameraSelector DEFAULT_BACK_CAMERA = CameraSelector.DEFAULT_BACK_CAMERA;
            Intrinsics.checkNotNullExpressionValue(DEFAULT_BACK_CAMERA, "DEFAULT_BACK_CAMERA");
            processCameraProvider.bindToLifecycle(bindDeviceQrCodeScanFragment, DEFAULT_BACK_CAMERA, build, build2);
        } catch (Exception unused) {
            bindDeviceQrCodeScanFragment.getParent().finishActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit startCamera$lambda$17$lambda$16$lambda$15$lambda$14(final BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, final ProcessCameraProvider processCameraProvider, final String qrResult) {
        Intrinsics.checkNotNullParameter(qrResult, "qrResult");
        ScreenQrCodeBinding screenQrCodeBinding = bindDeviceQrCodeScanFragment.binding;
        if (screenQrCodeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            screenQrCodeBinding = null;
        }
        screenQrCodeBinding.cameraPreview.post(new Runnable() { // from class: com.moneyfarm.sections.mfa.fragments.bindDevice.BindDeviceQrCodeScanFragment$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                BindDeviceQrCodeScanFragment.startCamera$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13(ProcessCameraProvider.this, bindDeviceQrCodeScanFragment, qrResult);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startCamera$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13(ProcessCameraProvider processCameraProvider, BindDeviceQrCodeScanFragment bindDeviceQrCodeScanFragment, String str) {
        processCameraProvider.unbindAll();
        SettingsViewModel mSettingsViewModel = bindDeviceQrCodeScanFragment.getMSettingsViewModel();
        Context requireContext = bindDeviceQrCodeScanFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        mSettingsViewModel.enrollWithQRCode(requireContext, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        getMCameraExecutor().shutdown();
    }
}
