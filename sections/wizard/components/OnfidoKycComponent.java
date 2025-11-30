package com.moneyfarm.sections.wizard.components;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.p002enum.Platform;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.sections.wizard.components.OnfidoKycComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMOnfidoKyc;
import com.moneyfarm.ui.CellFormItem;
import com.moneyfarm.ui.CellFormItemSelectionDetailed;
import com.moneyfarm.ui.HeaderBaseMarkdown;
import com.moneyfarm.ui.HeaderIconMarkdown;
import com.onfido.android.sdk.capture.ExitCode;
import com.onfido.android.sdk.capture.Onfido;
import com.onfido.android.sdk.capture.OnfidoConfig;
import com.onfido.android.sdk.capture.OnfidoFactory;
import com.onfido.android.sdk.capture.analytics.OnfidoAnalyticsEvent;
import com.onfido.android.sdk.capture.analytics.OnfidoAnalyticsEventListener;
import com.onfido.android.sdk.capture.analytics.OnfidoAnalyticsPropertyKey;
import com.onfido.android.sdk.capture.errors.OnfidoException;
import com.onfido.android.sdk.capture.model.NFCOptions;
import com.onfido.android.sdk.capture.token.TokenExpirationHandler;
import com.onfido.android.sdk.capture.ui.camera.face.FaceCaptureVariant;
import com.onfido.android.sdk.capture.upload.Captures;
import com.onfido.android.sdk.capture.upload.Face;
import io.sentry.protocol.Request;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: OnfidoKycComponent.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0002\"#B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u001a\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/OnfidoKycComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mHeader", "Lcom/moneyfarm/ui/HeaderIconMarkdown;", "mOnfidoClient", "Lcom/onfido/android/sdk/capture/Onfido;", "singleComponentModeEnabled", "", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "setupWeights", "contentWeight", "", "sdkToken", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "documentData", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMOnfidoKyc$DocumentData;", "showError", "onActivityResult", "resultCode", "", "data", "Landroid/content/Intent;", "Companion", "ExpirationHandler", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class OnfidoKycComponent extends AbsComponent {
    private static final long EXTRA_TIME_MILLIS = 300000;
    private final UiComponentSimpleContainerBinding binding;
    private final HeaderIconMarkdown mHeader;
    private final Onfido mOnfidoClient;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: OnfidoKycComponent.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VMOnfidoKyc.Status.values().length];
            try {
                iArr[VMOnfidoKyc.Status.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VMOnfidoKyc.Status.Success.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public boolean singleComponentModeEnabled() {
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ OnfidoKycComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OnfidoKycComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r3, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        HeaderIconMarkdown headerIconMarkdown = new HeaderIconMarkdown(context);
        this.mHeader = headerIconMarkdown;
        this.itemView.setId(R.id.wizard_onfido_component);
        headerIconMarkdown.setId(R.id.wizard_onfido_component_header);
        OnfidoFactory.Companion companion = OnfidoFactory.INSTANCE;
        Context context2 = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.mOnfidoClient = companion.create(context2).getClient();
    }

    /* compiled from: OnfidoKycComponent.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JT\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2:\u0010\f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0015\u0012\u0013\u0018\u00010\u0011¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00070\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/OnfidoKycComponent$Companion;", "", "<init>", "()V", "EXTRA_TIME_MILLIS", "", "getSdkToken", "", "activity", "Landroid/app/Activity;", "applicationId", "", "onSdkToken", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "token", "Lcom/moneyfarm/data/network/model/MfError;", "error", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void getSdkToken(Activity activity, String applicationId, final Function2<? super String, ? super MfError, Unit> onSdkToken) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(onSdkToken, "onSdkToken");
            Datamanager.INSTANCE.postKycSdkToken(activity, applicationId, new MfClientManager.MFCallback<Map<String, ? extends Object>>() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$Companion$getSdkToken$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(Map<String, ? extends Object> response) {
                    Function2<String, MfError, Unit> function2 = onSdkToken;
                    Object obj = response != null ? response.get("sdkToken") : null;
                    function2.invoke(obj instanceof String ? (String) obj : null, null);
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    onSdkToken.invoke(null, error);
                }
            });
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(final VMComponent component) {
        String title;
        String markdown;
        boolean z;
        int i;
        float f;
        int i2;
        List<VMOnfidoKyc.DocumentData> documents;
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMOnfidoKyc) {
            OnfidoConfig.Companion companion = OnfidoConfig.INSTANCE;
            Context context = this.binding.getRoot().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.builder(context).withAnalyticsEventListener(new OnfidoAnalyticsEventListener() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$setupComponent$1
                @Override // com.onfido.android.sdk.capture.analytics.OnfidoAnalyticsEventListener
                public void onEvent(OnfidoAnalyticsEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    String str = event.getProperties().get(OnfidoAnalyticsPropertyKey.SCREEN_NAME);
                    if (str != null) {
                        VMComponent vMComponent = VMComponent.this;
                        String lowerCase = str.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        VMComponent.trackComponentEvent$default(vMComponent, StringsKt.replace$default(lowerCase, "_", InstrumentUtils.INSTRUMENT_VALUE_PLACEHOLDER, false, 4, (Object) null), null, 2, null);
                    }
                }
            });
            this.binding.contentWrapper.removeAllViews();
            VMOnfidoKyc vMOnfidoKyc = (VMOnfidoKyc) component;
            int i3 = WhenMappings.$EnumSwitchMapping$0[vMOnfidoKyc.getStatus().ordinal()];
            if (i3 == 1) {
                title = component.getTitle();
                markdown = component.getMarkdown();
                z = true;
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                title = MfS.INSTANCE.smithers(component.getTitleKey() + ".success", new MfSParam[0]);
                markdown = MfS.INSTANCE.smithers(component.getMarkdownKey() + ".success", new MfSParam[0]);
                z = false;
            }
            if (getParent().singleComponentMode() && vMOnfidoKyc.getStatus() == VMOnfidoKyc.Status.Success) {
                this.mHeader.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16));
                i = R.dimen.HeaderIconLargeHeight;
                f = 1.0f;
                i2 = 1;
            } else {
                this.mHeader.setPaddingRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin24), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin12));
                i = R.dimen.HeaderIconMediumHeight;
                f = 0.0f;
                i2 = 3;
            }
            this.mHeader.setIcon(0, Integer.valueOf(i2));
            this.mHeader.setIconSize(i, -2);
            HeaderBaseMarkdown.setTitle$default(this.mHeader, null, 0, 2, null);
            this.mHeader.setSubtitle(title, i2);
            this.mHeader.setMarkdown(markdown, i2, Integer.valueOf(com.moneyfarm.designSystem.R.color.TextLabelLight));
            this.binding.contentWrapper.addView(this.mHeader);
            setupWeights(f);
            if (!z || (documents = vMOnfidoKyc.getDocuments()) == null) {
                return;
            }
            for (final VMOnfidoKyc.DocumentData documentData : documents) {
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                CellFormItemSelectionDetailed cellFormItemSelectionDetailed = new CellFormItemSelectionDetailed(context2);
                CellFormItemSelectionDetailed.showChevron$default(cellFormItemSelectionDetailed, false, 1, null);
                cellFormItemSelectionDetailed.collapseTopIfEmpty(true);
                CellFormItem.collapseBottomIfEmpty$default(cellFormItemSelectionDetailed, true, false, false, 6, null);
                cellFormItemSelectionDetailed.setPaddingBottomRes(R.dimen.CommonMargin4);
                cellFormItemSelectionDetailed.setIcon(documentData.getIcon());
                cellFormItemSelectionDetailed.setText(MfS.INSTANCE.m12700smithersCeaDx_A(documentData.m21198getLabelJxLJQgU(), new MfSParam[0]));
                cellFormItemSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        OnfidoKycComponent.setupComponent$lambda$1$lambda$0(OnfidoKycComponent.this, documentData, view);
                    }
                });
                this.binding.contentWrapper.addView(cellFormItemSelectionDetailed);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$1$lambda$0(OnfidoKycComponent onfidoKycComponent, VMOnfidoKyc.DocumentData documentData, View view) {
        onfidoKycComponent.getParent().setLoading(true);
        onfidoKycComponent.sdkToken(onfidoKycComponent.getParent().getPageFragment(), documentData);
    }

    private final void setupWeights(float contentWeight) {
        ViewGroup.LayoutParams layoutParams = this.binding.contentWrapper.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).weight = contentWeight;
        ViewGroup.LayoutParams layoutParams2 = this.mHeader.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams2).weight = contentWeight;
    }

    private final void sdkToken(final Fragment fragment, final VMOnfidoKyc.DocumentData documentData) {
        VMComponent mComponent = getMComponent();
        final VMOnfidoKyc vMOnfidoKyc = mComponent instanceof VMOnfidoKyc ? (VMOnfidoKyc) mComponent : null;
        if (vMOnfidoKyc == null) {
            return;
        }
        final String packageName = fragment.requireContext().getPackageName();
        Companion companion = INSTANCE;
        FragmentActivity requireActivity = fragment.requireActivity();
        Intrinsics.checkNotNull(packageName);
        companion.getSdkToken(requireActivity, packageName, new Function2() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit sdkToken$lambda$2;
                sdkToken$lambda$2 = OnfidoKycComponent.sdkToken$lambda$2(OnfidoKycComponent.this, fragment, packageName, vMOnfidoKyc, documentData, (String) obj, (MfError) obj2);
                return sdkToken$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit sdkToken$lambda$2(OnfidoKycComponent onfidoKycComponent, Fragment fragment, String str, VMOnfidoKyc vMOnfidoKyc, VMOnfidoKyc.DocumentData documentData, String str2, MfError mfError) {
        onfidoKycComponent.getParent().setLoading(false);
        if (str2 != null) {
            FragmentActivity pageActivity = onfidoKycComponent.getParent().getPageActivity();
            MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
            if (mfAbsPinActivity != null) {
                mfAbsPinActivity.skipPasscodeOnResume(300000L);
            }
            ActivityResultLauncher<Intent> activityResultLauncher = onfidoKycComponent.getParent().getActivityResultLauncher();
            Onfido onfido = onfidoKycComponent.mOnfidoClient;
            OnfidoConfig.Companion companion = OnfidoConfig.INSTANCE;
            Context requireContext = fragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            OnfidoConfig.Builder builder = companion.builder(requireContext);
            Intrinsics.checkNotNull(str);
            OnfidoConfig.Builder withNFC = builder.withSDKToken(str2, new ExpirationHandler(str)).withNFC(NFCOptions.Disabled.INSTANCE);
            Locale locale = Datamanager.INSTANCE.getPlatform() == Platform.IT ? Locale.ITALIAN : Locale.ENGLISH;
            Intrinsics.checkNotNull(locale);
            activityResultLauncher.launch(onfido.createIntent(withNFC.withLocale(locale).withCustomFlow(vMOnfidoKyc.getCustomFlow(documentData)).build()));
        } else {
            MfAlertUtils.INSTANCE.showError(fragment.getActivity(), mfError);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showError() {
        MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
        Context context = this.itemView.getContext();
        MfS.Companion companion2 = MfS.INSTANCE;
        VMComponent mComponent = getMComponent();
        String smithers = companion2.smithers((mComponent != null ? mComponent.getTitleKey() : null) + ".error", new MfSParam[0]);
        MfS.Companion companion3 = MfS.INSTANCE;
        VMComponent mComponent2 = getMComponent();
        AlertDialog showMessage = companion.showMessage(context, smithers, companion3.smithers((mComponent2 != null ? mComponent2.getMarkdownKey() : null) + ".error", new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13917getGenericOkJxLJQgU(), new MfSParam[0]), (DialogInterface.OnClickListener) null);
        if (showMessage != null) {
            showMessage.setCancelable(false);
        }
        if (showMessage != null) {
            showMessage.setCanceledOnTouchOutside(false);
        }
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onActivityResult(int resultCode, Intent data) {
        super.onActivityResult(resultCode, data);
        this.mOnfidoClient.handleActivityResult(resultCode, data, new Onfido.OnfidoResultListener() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$onActivityResult$1

            /* compiled from: OnfidoKycComponent.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[FaceCaptureVariant.values().length];
                    try {
                        iArr[FaceCaptureVariant.PHOTO.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[FaceCaptureVariant.VIDEO.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[FaceCaptureVariant.MOTION.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // com.onfido.android.sdk.capture.Onfido.OnfidoResultListener
            public void userCompleted(Captures captures) {
                Intrinsics.checkNotNullParameter(captures, "captures");
                FragmentActivity pageActivity = OnfidoKycComponent.this.getParent().getPageActivity();
                MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
                if (mfAbsPinActivity != null) {
                    mfAbsPinActivity.undoSkipPasscodeOnResume();
                }
                VMComponent mComponent = OnfidoKycComponent.this.getMComponent();
                VMOnfidoKyc vMOnfidoKyc = mComponent instanceof VMOnfidoKyc ? (VMOnfidoKyc) mComponent : null;
                if (vMOnfidoKyc != null) {
                    OnfidoKycComponent onfidoKycComponent = OnfidoKycComponent.this;
                    VMOnfidoKyc vMOnfidoKyc2 = vMOnfidoKyc;
                    VMComponent.trackComponentEvent$default(vMOnfidoKyc2, "flow-completed", null, 2, null);
                    vMOnfidoKyc.setStatus(VMOnfidoKyc.Status.Success);
                    Face face = captures.getFace();
                    FaceCaptureVariant variant = face != null ? face.getVariant() : null;
                    int i = variant == null ? -1 : WhenMappings.$EnumSwitchMapping$0[variant.ordinal()];
                    if (i != -1) {
                        if (i == 1) {
                            vMOnfidoKyc.setFaceVariant(VMOnfidoKyc.FaceVariant.Photo);
                        } else if (i == 2) {
                            vMOnfidoKyc.setFaceVariant(VMOnfidoKyc.FaceVariant.Video);
                        } else {
                            if (i != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            vMOnfidoKyc.setFaceVariant(VMOnfidoKyc.FaceVariant.Motion);
                        }
                    }
                    onfidoKycComponent.setupComponent(vMOnfidoKyc2);
                }
            }

            @Override // com.onfido.android.sdk.capture.Onfido.OnfidoResultListener
            public void userExited(ExitCode exitCode) {
                Intrinsics.checkNotNullParameter(exitCode, "exitCode");
                FragmentActivity pageActivity = OnfidoKycComponent.this.getParent().getPageActivity();
                MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
                if (mfAbsPinActivity != null) {
                    mfAbsPinActivity.undoSkipPasscodeOnResume();
                }
                VMComponent mComponent = OnfidoKycComponent.this.getMComponent();
                VMOnfidoKyc vMOnfidoKyc = mComponent instanceof VMOnfidoKyc ? (VMOnfidoKyc) mComponent : null;
                if (vMOnfidoKyc != null) {
                    OnfidoKycComponent onfidoKycComponent = OnfidoKycComponent.this;
                    VMOnfidoKyc vMOnfidoKyc2 = vMOnfidoKyc;
                    VMComponent.trackComponentEvent$default(vMOnfidoKyc2, "flow-cancelled", null, 2, null);
                    onfidoKycComponent.setupComponent(vMOnfidoKyc2);
                }
            }

            @Override // com.onfido.android.sdk.capture.Onfido.OnfidoResultListener
            public void onError(OnfidoException exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                FragmentActivity pageActivity = OnfidoKycComponent.this.getParent().getPageActivity();
                MfAbsPinActivity mfAbsPinActivity = pageActivity instanceof MfAbsPinActivity ? (MfAbsPinActivity) pageActivity : null;
                if (mfAbsPinActivity != null) {
                    mfAbsPinActivity.undoSkipPasscodeOnResume();
                }
                VMComponent mComponent = OnfidoKycComponent.this.getMComponent();
                VMOnfidoKyc vMOnfidoKyc = mComponent instanceof VMOnfidoKyc ? (VMOnfidoKyc) mComponent : null;
                if (vMOnfidoKyc != null) {
                    OnfidoKycComponent onfidoKycComponent = OnfidoKycComponent.this;
                    VMOnfidoKyc vMOnfidoKyc2 = vMOnfidoKyc;
                    VMComponent.trackComponentEvent$default(vMOnfidoKyc2, "flow-error", null, 2, null);
                    onfidoKycComponent.setupComponent(vMOnfidoKyc2);
                    onfidoKycComponent.showError();
                }
            }
        });
    }

    /* compiled from: OnfidoKycComponent.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00070\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/OnfidoKycComponent$ExpirationHandler;", "Lcom/onfido/android/sdk/capture/token/TokenExpirationHandler;", "applicationId", "", "<init>", "(Ljava/lang/String;)V", "refreshToken", "", "injectNewToken", "Lkotlin/Function1;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ExpirationHandler implements TokenExpirationHandler {
        public static final int $stable = 0;
        private final String applicationId;

        public ExpirationHandler(String applicationId) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            this.applicationId = applicationId;
        }

        @Override // com.onfido.android.sdk.capture.token.TokenExpirationHandler
        public void refreshToken(final Function1<? super String, Unit> injectNewToken) {
            Intrinsics.checkNotNullParameter(injectNewToken, "injectNewToken");
            OnfidoKycComponent.INSTANCE.getSdkToken(null, this.applicationId, new Function2() { // from class: com.moneyfarm.sections.wizard.components.OnfidoKycComponent$ExpirationHandler$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit refreshToken$lambda$0;
                    refreshToken$lambda$0 = OnfidoKycComponent.ExpirationHandler.refreshToken$lambda$0(Function1.this, (String) obj, (MfError) obj2);
                    return refreshToken$lambda$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit refreshToken$lambda$0(Function1 function1, String str, MfError mfError) {
            if (str != null) {
                function1.invoke(str);
            }
            return Unit.INSTANCE;
        }
    }
}
