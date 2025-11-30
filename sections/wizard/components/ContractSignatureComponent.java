package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import com.moneyfarm.R;
import com.moneyfarm.databinding.EntryWizardContractSignatureWebviewBinding;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMContractSignature;
import com.moneyfarm.ui.ButtonSimple;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContractSignatureComponent.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u00020\u00108\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0012\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/ContractSignatureComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "mUrlObserver", "Landroidx/lifecycle/Observer;", "", "mDocumentStateObserver", "", "mWebViewBinding", "Lcom/moneyfarm/databinding/EntryWizardContractSignatureWebviewBinding;", "getMWebViewBinding$annotations", "()V", "getMWebViewBinding", "()Lcom/moneyfarm/databinding/EntryWizardContractSignatureWebviewBinding;", "mButton", "Lcom/moneyfarm/ui/ButtonSimple;", "getMButton$annotations", "getMButton", "()Lcom/moneyfarm/ui/ButtonSimple;", "setupComponent", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ContractSignatureComponent extends AbsComponent {
    public static final int $stable = 8;
    private final ButtonSimple mButton;
    private final Observer<Unit> mDocumentStateObserver;
    private final Observer<String> mUrlObserver;
    private final EntryWizardContractSignatureWebviewBinding mWebViewBinding;

    public static /* synthetic */ void getMButton$annotations() {
    }

    public static /* synthetic */ void getMWebViewBinding$annotations() {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ ContractSignatureComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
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
    public ContractSignatureComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent) {
        super(r8, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mUrlObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.ContractSignatureComponent$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContractSignatureComponent.mUrlObserver$lambda$0(ContractSignatureComponent.this, (String) obj);
            }
        };
        this.mDocumentStateObserver = new Observer() { // from class: com.moneyfarm.sections.wizard.components.ContractSignatureComponent$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                ContractSignatureComponent.mDocumentStateObserver$lambda$1(ContractSignatureComponent.this, (Unit) obj);
            }
        };
        EntryWizardContractSignatureWebviewBinding inflate = EntryWizardContractSignatureWebviewBinding.inflate(LayoutInflater.from(binding.getRoot().getContext()));
        HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
        WebView webView = inflate.webView;
        Intrinsics.checkNotNullExpressionValue(webView, "webView");
        companion.setupWebView(webView);
        inflate.webView.getSettings().setLoadWithOverviewMode(false);
        inflate.webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.moneyfarm.sections.wizard.components.ContractSignatureComponent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean mWebViewBinding$lambda$3$lambda$2;
                mWebViewBinding$lambda$3$lambda$2 = ContractSignatureComponent.mWebViewBinding$lambda$3$lambda$2(ContractSignatureComponent.this, view, motionEvent);
                return mWebViewBinding$lambda$3$lambda$2;
            }
        });
        inflate.webView.setWebViewClient(new WebViewClient());
        Intrinsics.checkNotNullExpressionValue(inflate, "apply(...)");
        this.mWebViewBinding = inflate;
        Context context = binding.getRoot().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ButtonSimple buttonSimple = new ButtonSimple(context, null, 0, 6, null);
        this.mButton = buttonSimple;
        this.itemView.setId(R.id.wizard_contract_signature_component);
        binding.contentWrapper.addView(inflate.getRoot());
        binding.contentWrapper.addView(buttonSimple);
        buttonSimple.setMarginRes(Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin8), Integer.valueOf(R.dimen.CommonMargin16), Integer.valueOf(R.dimen.CommonMargin4));
        buttonSimple.setStyle(ButtonSimple.Style.Primary.INSTANCE);
        ButtonSimple.setText$default(buttonSimple, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m14915getPipSignatureContractSignatureNextJxLJQgU(), new MfSParam[0]), false, 2, null);
        buttonSimple.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.ContractSignatureComponent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MultiComponentPageDelegate.onLoad$default(ContractSignatureComponent.this.getParent(), null, null, null, null, null, 31, null);
            }
        });
        buttonSimple.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mUrlObserver$lambda$0(ContractSignatureComponent contractSignatureComponent, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contractSignatureComponent.mWebViewBinding.webView.loadUrl(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mDocumentStateObserver$lambda$1(ContractSignatureComponent contractSignatureComponent, Unit it) {
        Intrinsics.checkNotNullParameter(it, "it");
        contractSignatureComponent.mButton.setEnabled(true);
    }

    public final EntryWizardContractSignatureWebviewBinding getMWebViewBinding() {
        return this.mWebViewBinding;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mWebViewBinding$lambda$3$lambda$2(ContractSignatureComponent contractSignatureComponent, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            contractSignatureComponent.getParent().enableScroll(false);
        } else if (action == 1 || action == 3) {
            contractSignatureComponent.getParent().enableScroll(true);
        }
        return false;
    }

    public final ButtonSimple getMButton() {
        return this.mButton;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMContractSignature) {
            VMContractSignature vMContractSignature = (VMContractSignature) component;
            vMContractSignature.getUrlLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mUrlObserver);
            vMContractSignature.getDocumentStateLiveData().observe(getParent().getPageFragment().getViewLifecycleOwner(), this.mDocumentStateObserver);
            vMContractSignature.poll();
        }
    }
}
