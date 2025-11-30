package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.BitmapUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.databinding.ScreenOnboardingDocumentUploadBinding;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMUpload;
import com.moneyfarm.ui.HeaderSection;
import defpackage.isNotAttached;
import java.io.File;
import java.io.FileOutputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.apache.commons.io.IOUtils;

/* compiled from: UploadComponent.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000f\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0010H\u0002J\u001e\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001e\u0010\u0015\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013H\u0002J\u001a\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0014H\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/UploadComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/ScreenOnboardingDocumentUploadBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/ScreenOnboardingDocumentUploadBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "updateComponent", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMUpload;", "takeFromCamera", "resultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "takeFromGallery", "onActivityResult", "resultCode", "", "data", "onRequestPermissionResult", "isGranted", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class UploadComponent extends AbsComponent implements DefaultLifecycleObserver {
    public static final int $stable = 8;
    private final ScreenOnboardingDocumentUploadBinding binding;

    /* compiled from: UploadComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VMUpload.ResultType.values().length];
            try {
                iArr[VMUpload.ResultType.Camera.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMUpload.ResultType.Gallery.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onCreate(LifecycleOwner lifecycleOwner) {
        super.onCreate(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onDestroy(LifecycleOwner lifecycleOwner) {
        super.onDestroy(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onPause(LifecycleOwner lifecycleOwner) {
        super.onPause(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onResume(LifecycleOwner lifecycleOwner) {
        super.onResume(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStart(LifecycleOwner lifecycleOwner) {
        super.onStart(lifecycleOwner);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public void onStop(LifecycleOwner lifecycleOwner) {
        super.onStop(lifecycleOwner);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ UploadComponent(ViewGroup viewGroup, ScreenOnboardingDocumentUploadBinding screenOnboardingDocumentUploadBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, screenOnboardingDocumentUploadBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            screenOnboardingDocumentUploadBinding = ScreenOnboardingDocumentUploadBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(screenOnboardingDocumentUploadBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UploadComponent(ViewGroup viewGroup, ScreenOnboardingDocumentUploadBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.itemView.setId(R.id.wizard_upload_component);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMUpload) {
            Fragment pageFragment = getParent().getPageFragment();
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(pageFragment), null, null, new UploadComponent$setupComponent$1$1(component, pageFragment, this, null), 3, null);
            VMUpload vMUpload = (VMUpload) component;
            this.binding.header.setTitle(vMUpload.pickerTitle());
            this.binding.header.setSubtitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17965getWizardComponentUploadInstructionsJxLJQgU(), new MfSParam[0]));
            HeaderSection.setPaddingRes$default(this.binding.header, null, Integer.valueOf(R.dimen.CommonMargin4), null, Integer.valueOf(R.dimen.CommonMargin4), 5, null);
            String markdownDescription = vMUpload.markdownDescription();
            if (StringsKt.isBlank(markdownDescription)) {
                this.binding.description.setVisibility(8);
            } else {
                this.binding.description.setMarkdown(markdownDescription);
                this.binding.description.setVisibility(0);
            }
            ImageView imageView = this.binding.placeholder;
            Context context = imageView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setColorFilter(DSExtensionsKt.tokenToColor(context, com.moneyfarm.designSystem.R.color.InterfaceNeutralLight));
            imageView.setImageResource(vMUpload.pickerPlaceholder().getResourceId());
            this.binding.tapOverlay.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.UploadComponent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    UploadComponent.setupComponent$lambda$5(UploadComponent.this, component, view);
                }
            });
            updateComponent(vMUpload);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$5(final UploadComponent uploadComponent, final VMComponent vMComponent, View view) {
        MfAlertUtils.INSTANCE.showMessage(view.getContext(), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17970getWizardComponentUploadPickerTitleJxLJQgU(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17966getWizardComponentUploadPickerOptionCameraJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.UploadComponent$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                UploadComponent.setupComponent$lambda$5$lambda$3(UploadComponent.this, vMComponent, dialogInterface, i);
            }
        }, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17968getWizardComponentUploadPickerOptionGalleryJxLJQgU(), new MfSParam[0]), new DialogInterface.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.UploadComponent$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                UploadComponent.setupComponent$lambda$5$lambda$4(UploadComponent.this, vMComponent, dialogInterface, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$5$lambda$3(UploadComponent uploadComponent, VMComponent vMComponent, DialogInterface dialogInterface, int i) {
        uploadComponent.takeFromCamera((VMUpload) vMComponent, uploadComponent.getParent().getActivityResultLauncher());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$5$lambda$4(UploadComponent uploadComponent, VMComponent vMComponent, DialogInterface dialogInterface, int i) {
        uploadComponent.takeFromGallery((VMUpload) vMComponent, uploadComponent.getParent().getActivityResultLauncher());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateComponent(VMUpload component) {
        Bitmap bitmap;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        VMUpload vMUpload = component;
        File tempFile = isNotAttached.getTempFile(context, vMUpload, false);
        if (tempFile.exists() && (component.isImage() || component.isPdf())) {
            this.binding.imageWrapper.setForeground(ContextCompat.getDrawable(this.binding.imageWrapper.getContext(), R.drawable.card_foreground_border_2dp));
            if (component.isImage()) {
                bitmap = BitmapUtils.INSTANCE.loadImage(tempFile, IConstantsKt.PREVIEW_IMAGE_MAX_SIZE);
            } else if (component.isPdf()) {
                BitmapUtils.Companion companion = BitmapUtils.INSTANCE;
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                bitmap = companion.loadImage(isNotAttached.renderPdf(tempFile, isNotAttached.getTempPDFRenderFile(context2, vMUpload)), IConstantsKt.PREVIEW_IMAGE_MAX_SIZE);
            } else {
                bitmap = null;
            }
            this.binding.image.setImageBitmap(bitmap);
            this.binding.placeholder.setVisibility(4);
            this.binding.image.setVisibility(0);
            this.binding.uploadedOverlay.setVisibility(4);
            Context context3 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            component.upload(context3);
            return;
        }
        if (component.pickerAlreadyUploaded()) {
            this.binding.imageWrapper.setForeground(ContextCompat.getDrawable(this.binding.imageWrapper.getContext(), R.drawable.card_foreground_border_2dp));
            this.binding.placeholder.setVisibility(0);
            this.binding.image.setVisibility(4);
            this.binding.uploadedOverlayLabel.setText(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17964getWizardComponentUploadDocumentUploadedJxLJQgU(), new MfSParam[0]));
            this.binding.uploadedOverlay.setVisibility(0);
            return;
        }
        this.binding.imageWrapper.setForeground(ContextCompat.getDrawable(this.binding.imageWrapper.getContext(), R.drawable.card_foreground_border_2dp_dashed));
        this.binding.placeholder.setVisibility(0);
        this.binding.image.setVisibility(4);
        this.binding.uploadedOverlay.setVisibility(4);
    }

    private final void takeFromCamera(VMUpload component, ActivityResultLauncher<Intent> resultLauncher) {
        FragmentActivity fragmentActivity;
        File createTempFile;
        PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (!companion.canAccessCamera(context)) {
            component.setWaitingForCameraPermission(true);
            PermissionUtils.INSTANCE.requestPermissionCamera(getParent().getPageActivity(), getParent().getRequestPermissionLauncher());
            return;
        }
        FragmentActivity pageActivity = getParent().getPageActivity();
        if (pageActivity == null || (createTempFile = component.createTempFile((fragmentActivity = pageActivity), true)) == null) {
            return;
        }
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
        if (mfAbsPinActivity != null) {
            MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
        }
        intent.putExtra("output", isNotAttached.getFileProviderUri(fragmentActivity, createTempFile));
        component.setWaitingForResult(VMUpload.ResultType.Camera);
        Intent createChooser = Intent.createChooser(intent, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17966getWizardComponentUploadPickerOptionCameraJxLJQgU(), new MfSParam[0]));
        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
        resultLauncher.launch(createChooser);
    }

    private final void takeFromGallery(VMUpload component, ActivityResultLauncher<Intent> resultLauncher) {
        FragmentActivity pageActivity = getParent().getPageActivity();
        if (pageActivity == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.OPEN_DOCUMENT");
        intent.setType("*/*");
        List<String> mimeTypes = component.mimeTypes();
        intent.putExtra("android.intent.extra.MIME_TYPES", mimeTypes != null ? (String[]) mimeTypes.toArray(new String[0]) : null);
        intent.addCategory("android.intent.category.OPENABLE");
        MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
        if (mfAbsPinActivity != null) {
            MfAbsPinActivity.skipPasscodeOnResume$default(mfAbsPinActivity, 0L, 1, null);
        }
        component.setWaitingForResult(VMUpload.ResultType.Gallery);
        Intent createChooser = Intent.createChooser(intent, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17968getWizardComponentUploadPickerOptionGalleryJxLJQgU(), new MfSParam[0]));
        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
        resultLauncher.launch(createChooser);
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onActivityResult(int resultCode, Intent data) {
        Uri data2;
        File createTempFile;
        super.onActivityResult(resultCode, data);
        FragmentActivity pageActivity = getParent().getPageActivity();
        if (pageActivity == null) {
            return;
        }
        VMComponent mComponent = getMComponent();
        VMUpload vMUpload = mComponent instanceof VMUpload ? (VMUpload) mComponent : null;
        if (vMUpload == null) {
            return;
        }
        VMUpload.ResultType waitingForResult = vMUpload.getWaitingForResult();
        int i = waitingForResult == null ? -1 : WhenMappings.$EnumSwitchMapping$0[waitingForResult.ordinal()];
        if (i != -1) {
            if (i == 1) {
                FragmentActivity fragmentActivity = pageActivity;
                VMUpload vMUpload2 = vMUpload;
                isNotAttached.getTempFile(fragmentActivity, vMUpload2, true).renameTo(isNotAttached.getTempFile(fragmentActivity, vMUpload2, false));
                vMUpload.setPickerAlreadyUploaded(false);
                vMUpload.setContentType("image/jpeg");
                vMUpload.setWaitingForResult(null);
                updateComponent(vMUpload);
                return;
            }
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            vMUpload.setPickerAlreadyUploaded(false);
            if (data == null || (data2 = data.getData()) == null || (createTempFile = vMUpload.createTempFile(pageActivity, false)) == null) {
                return;
            }
            vMUpload.setContentType(pageActivity.getContentResolver().getType(data2));
            vMUpload.setWaitingForResult(null);
            IOUtils.copy(pageActivity.getContentResolver().openInputStream(data2), new FileOutputStream(createTempFile));
            updateComponent(vMUpload);
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onRequestPermissionResult(boolean isGranted) {
        super.onRequestPermissionResult(isGranted);
        VMComponent mComponent = getMComponent();
        VMUpload vMUpload = mComponent instanceof VMUpload ? (VMUpload) mComponent : null;
        if (vMUpload != null && vMUpload.isWaitingForCameraPermission()) {
            vMUpload.setWaitingForCameraPermission(false);
            if (isGranted) {
                takeFromCamera(vMUpload, getParent().getActivityResultLauncher());
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.showRationaleForCamera(context);
        }
    }
}
