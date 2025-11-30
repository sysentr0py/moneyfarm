package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.IConstantsKt;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.utils.BitmapUtils;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.databinding.ScreenOnboardingDocumentReaderBinding;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.html.HtmlActivity;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMDocumentReader;
import com.moneyfarm.ui.ButtonSimple;
import defpackage.isNotAttached;
import java.io.File;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;

/* compiled from: DocumentReaderComponent.kt */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 &2\u00020\u0001:\u0001&B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0002J\u0010\u0010\u0011\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0012H\u0002J\u0010\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0012H\u0002J\u0010\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J?\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00122%\b\u0002\u0010\u0019\u001a\u001f\u0012\u0013\u0012\u00110\u001b¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(\u001e\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aH\u0002JA\u0010\u001f\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00122'\b\u0002\u0010\u0019\u001a!\u0012\u0015\u0012\u0013\u0018\u00010 ¢\u0006\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\b(!\u0012\u0004\u0012\u00020\r\u0018\u00010\u001aH\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u001bH\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001bH\u0002J \u0010%\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/DocumentReaderComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/ScreenOnboardingDocumentReaderBinding;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/ScreenOnboardingDocumentReaderBinding;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;)V", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "getPdf", "loadHtml", "Lcom/moneyfarm/sections/wizard/viewmodels/components/VMDocumentReader;", "loadPdf", "onRequestPermissionResult", "isGranted", "", "loadHtmlContract", "parent", "onComplete", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "htmlBody", "loadPdfContract", "Ljava/io/File;", "file", "contractKey", "url", "getHtmlContract", "setHtmlContract", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class DocumentReaderComponent extends AbsComponent {
    private static final String TEMP_FILENAME = "tempReaderDocument.pdf";
    private final ScreenOnboardingDocumentReaderBinding binding;
    private final Datamanager datamanager;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ DocumentReaderComponent(ViewGroup viewGroup, ScreenOnboardingDocumentReaderBinding screenOnboardingDocumentReaderBinding, Datamanager datamanager, MultiComponentPageDelegate multiComponentPageDelegate, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, screenOnboardingDocumentReaderBinding, datamanager, multiComponentPageDelegate);
        if ((i & 2) != 0) {
            screenOnboardingDocumentReaderBinding = ScreenOnboardingDocumentReaderBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(screenOnboardingDocumentReaderBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DocumentReaderComponent(ViewGroup viewGroup, ScreenOnboardingDocumentReaderBinding binding, Datamanager datamanager, MultiComponentPageDelegate multiPageComponent) {
        super(r3, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.binding = binding;
        this.datamanager = datamanager;
        this.itemView.setId(R.id.wizard_document_reader_component);
        HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
        WebView html = binding.html;
        Intrinsics.checkNotNullExpressionValue(html, "html");
        companion.setupWebView(html);
        binding.btnSave.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
        ButtonSimple.setText$default(binding.btnSave, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17672getWizardComponentDocumentReaderSaveJxLJQgU(), new MfSParam[0]), false, 2, null);
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean _init_$lambda$0;
                _init_$lambda$0 = DocumentReaderComponent._init_$lambda$0(DocumentReaderComponent.this, view, motionEvent);
                return _init_$lambda$0;
            }
        };
        binding.html.setOnTouchListener(onTouchListener);
        binding.pdfScroll.setOnTouchListener(onTouchListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(DocumentReaderComponent documentReaderComponent, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            documentReaderComponent.getParent().enableScroll(false);
        } else if (action == 1 || action == 3) {
            documentReaderComponent.getParent().enableScroll(true);
        }
        return false;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMDocumentReader) {
            this.binding.btnSave.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DocumentReaderComponent.this.getPdf();
                }
            });
            VMDocumentReader vMDocumentReader = (VMDocumentReader) component;
            boolean z = vMDocumentReader.getHtmlUrl().length() > 0;
            boolean z2 = vMDocumentReader.getPdfUrl().length() > 0;
            this.binding.html.setVisibility(4);
            this.binding.pdfScroll.setVisibility(4);
            if (z && z2) {
                this.binding.btnSave.setVisibility(0);
                loadHtml(vMDocumentReader);
            } else if (z) {
                this.binding.btnSave.setVisibility(8);
                loadHtml(vMDocumentReader);
            } else if (z2) {
                this.binding.btnSave.setVisibility(0);
                loadPdf(vMDocumentReader);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPdf() {
        FragmentActivity pageActivity;
        VMComponent mComponent = getMComponent();
        VMDocumentReader vMDocumentReader = mComponent instanceof VMDocumentReader ? (VMDocumentReader) mComponent : null;
        if (vMDocumentReader == null || (pageActivity = getParent().getPageActivity()) == null) {
            return;
        }
        String pdfUrl = vMDocumentReader.getPdfUrl();
        String pdfFileName = vMDocumentReader.getPdfFileName();
        if (StringsKt.isBlank(pdfFileName)) {
            pdfFileName = isNotAttached.toFileName$default(pdfUrl, null, 1, null);
            if (!StringsKt.endsWith$default(pdfFileName, ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION, false, 2, (Object) null)) {
                pdfFileName = pdfFileName + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
            }
        }
        String str = pdfFileName;
        FragmentActivity fragmentActivity = pageActivity;
        if (!PermissionUtils.INSTANCE.canWriteExternalStorage(fragmentActivity)) {
            vMDocumentReader.setWaitingForStoragePermission(true);
            PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(pageActivity, getParent().getRequestPermissionLauncher());
        } else {
            CommonUtils.INSTANCE.download(fragmentActivity, "https://api.moneyfarm.com/" + pdfUrl, str);
        }
    }

    private final void loadHtml(VMDocumentReader component) {
        String htmlContract = getHtmlContract(getParent(), component.getHtmlUrl());
        if (htmlContract.length() == 0) {
            loadHtmlContract(getParent(), component, new Function1() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit loadHtml$lambda$4;
                    loadHtml$lambda$4 = DocumentReaderComponent.loadHtml$lambda$4(DocumentReaderComponent.this, (String) obj);
                    return loadHtml$lambda$4;
                }
            });
            return;
        }
        HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
        WebView html = this.binding.html;
        Intrinsics.checkNotNullExpressionValue(html, "html");
        HtmlActivity.Companion.loadHtmlContent$default(companion, html, htmlContract, null, null, 12, null);
        this.binding.html.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadHtml$lambda$4(DocumentReaderComponent documentReaderComponent, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        HtmlActivity.Companion companion = HtmlActivity.INSTANCE;
        WebView html = documentReaderComponent.binding.html;
        Intrinsics.checkNotNullExpressionValue(html, "html");
        HtmlActivity.Companion.loadHtmlContent$default(companion, html, it, null, null, 12, null);
        documentReaderComponent.binding.html.setVisibility(0);
        return Unit.INSTANCE;
    }

    private final void loadPdf(final VMDocumentReader component) {
        loadPdfContract(getParent(), component, new Function1() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit loadPdf$lambda$5;
                loadPdf$lambda$5 = DocumentReaderComponent.loadPdf$lambda$5(DocumentReaderComponent.this, component, (File) obj);
                return loadPdf$lambda$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadPdf$lambda$5(DocumentReaderComponent documentReaderComponent, VMDocumentReader vMDocumentReader, File file) {
        if (file == null) {
            return Unit.INSTANCE;
        }
        ImageView imageView = documentReaderComponent.binding.pdf;
        BitmapUtils.Companion companion = BitmapUtils.INSTANCE;
        Context context = documentReaderComponent.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageBitmap(companion.loadImage(isNotAttached.renderPdf(file, isNotAttached.getTempPDFRenderFile(context, vMDocumentReader)), IConstantsKt.PREVIEW_IMAGE_MAX_SIZE));
        documentReaderComponent.binding.pdfScroll.setVisibility(0);
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void onRequestPermissionResult(boolean isGranted) {
        super.onRequestPermissionResult(isGranted);
        VMComponent mComponent = getMComponent();
        VMDocumentReader vMDocumentReader = mComponent instanceof VMDocumentReader ? (VMDocumentReader) mComponent : null;
        if (vMDocumentReader != null && vMDocumentReader.isWaitingForStoragePermission()) {
            vMDocumentReader.setWaitingForStoragePermission(false);
            if (isGranted) {
                getPdf();
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            companion.showRationaleForWriteExternalStorage(context);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadHtmlContract$default(DocumentReaderComponent documentReaderComponent, MultiComponentPageDelegate multiComponentPageDelegate, VMDocumentReader vMDocumentReader, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        documentReaderComponent.loadHtmlContract(multiComponentPageDelegate, vMDocumentReader, function1);
    }

    private final void loadHtmlContract(final MultiComponentPageDelegate parent, VMDocumentReader component, final Function1<? super String, Unit> onComplete) {
        parent.setLoading(true);
        final String htmlUrl = component.getHtmlUrl();
        Datamanager.genericGET$default(this.datamanager, parent.getPageActivity(), (Map) null, htmlUrl, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$loadHtmlContract$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                String str;
                if (response == null || (str = response.string()) == null) {
                    str = "";
                }
                DocumentReaderComponent.this.setHtmlContract(parent, htmlUrl, str);
                parent.setLoading(false);
                Function1<String, Unit> function1 = onComplete;
                if (function1 != null) {
                    function1.invoke(str);
                }
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                parent.setLoading(false);
                Function1<String, Unit> function1 = onComplete;
                if (function1 != null) {
                    function1.invoke("");
                }
            }
        }, 2, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadPdfContract$default(DocumentReaderComponent documentReaderComponent, MultiComponentPageDelegate multiComponentPageDelegate, VMDocumentReader vMDocumentReader, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        documentReaderComponent.loadPdfContract(multiComponentPageDelegate, vMDocumentReader, function1);
    }

    private final void loadPdfContract(final MultiComponentPageDelegate parent, VMDocumentReader component, final Function1<? super File, Unit> onComplete) {
        final Context context = parent.getPageFragment().getContext();
        if (context == null) {
            return;
        }
        parent.setLoading(true);
        Datamanager.genericGET$default(this.datamanager, parent.getPageActivity(), (Map) null, component.getPdfUrl(), new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.wizard.components.DocumentReaderComponent$loadPdfContract$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(ResponseBody response) {
                if (response == null) {
                    MultiComponentPageDelegate.this.setLoading(false);
                    Function1<File, Unit> function1 = onComplete;
                    if (function1 != null) {
                        function1.invoke(null);
                        return;
                    }
                    return;
                }
                File file = new File(context.getCacheDir(), "tempReaderDocument.pdf");
                CommonUtils.INSTANCE.writeFile(file, response.byteStream());
                MultiComponentPageDelegate.this.setLoading(false);
                Function1<File, Unit> function12 = onComplete;
                if (function12 != null) {
                    function12.invoke(file);
                }
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                MultiComponentPageDelegate.this.setLoading(false);
                Function1<File, Unit> function1 = onComplete;
                if (function1 != null) {
                    function1.invoke(null);
                }
            }
        }, 2, (Object) null);
    }

    private final String contractKey(String url) {
        return "PARAM_HTML_CONTRACT_" + url;
    }

    private final String getHtmlContract(MultiComponentPageDelegate parent, String url) {
        Object param = parent.getParam(contractKey(url));
        String str = param instanceof String ? (String) param : null;
        return str == null ? "" : str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setHtmlContract(MultiComponentPageDelegate parent, String url, String htmlBody) {
        parent.setParam(contractKey(url), htmlBody);
    }
}
