package com.moneyfarm.sections.wizard.components;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.data.repositories.ForeignTaxFormRepositoryImpl;
import com.moneyfarm.databinding.UiComponentSimpleContainerBinding;
import com.moneyfarm.databinding.WizardDocumentReaderPreviewActivityBinding;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent;
import com.moneyfarm.sections.wizard.pages.MultiComponentPageDelegate;
import com.moneyfarm.sections.wizard.viewmodels.VMComponent;
import com.moneyfarm.sections.wizard.viewmodels.components.VMMultiDocumentReader;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.pdfview.PDFView;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.ResponseBody;

/* compiled from: MultiDocumentReaderComponent.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0002\u001d\u001eB)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J \u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002JA\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122'\b\u0002\u0010\u0017\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0019¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\u0004\u0012\u00020\r\u0018\u00010\u0018H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent;", "Lcom/moneyfarm/sections/wizard/components/AbsComponent;", "viewGroup", "Landroid/view/ViewGroup;", "binding", "Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;", "multiPageComponent", "Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "<init>", "(Landroid/view/ViewGroup;Lcom/moneyfarm/databinding/UiComponentSimpleContainerBinding;Lcom/moneyfarm/sections/wizard/pages/MultiComponentPageDelegate;Lcom/moneyfarm/core/Datamanager;)V", "setupComponent", "", "component", "Lcom/moneyfarm/sections/wizard/viewmodels/VMComponent;", "preloadPdf", "title", "", "pdfPath", "filename", "loadPdfContract", "parent", "onComplete", "Lkotlin/Function1;", "Ljava/io/File;", "Lkotlin/ParameterName;", "name", "file", "Companion", "DocumentReaderPreviewActivity", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class MultiDocumentReaderComponent extends AbsComponent {
    private static final String TEMP_FILENAME = "tempReaderDocument.pdf";
    private final UiComponentSimpleContainerBinding binding;
    private final Datamanager datamanager;
    public static final int $stable = 8;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ MultiDocumentReaderComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding uiComponentSimpleContainerBinding, MultiComponentPageDelegate multiComponentPageDelegate, Datamanager datamanager, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, uiComponentSimpleContainerBinding, multiComponentPageDelegate, datamanager);
        if ((i & 2) != 0) {
            uiComponentSimpleContainerBinding = UiComponentSimpleContainerBinding.inflate(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(uiComponentSimpleContainerBinding, "inflate(...)");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MultiDocumentReaderComponent(ViewGroup viewGroup, UiComponentSimpleContainerBinding binding, MultiComponentPageDelegate multiPageComponent, Datamanager datamanager) {
        super(r2, multiPageComponent);
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(multiPageComponent, "multiPageComponent");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        LinearLayout root = binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.datamanager = datamanager;
        this.itemView.setId(R.id.wizard_multi_document_reader_component);
        UiComponentSimpleContainerBinding bind = UiComponentSimpleContainerBinding.bind(this.itemView);
        Intrinsics.checkNotNullExpressionValue(bind, "bind(...)");
        this.binding = bind;
    }

    @Override // com.moneyfarm.sections.wizard.components.AbsComponent
    public void setupComponent(VMComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        super.setupComponent(component);
        if (component instanceof VMMultiDocumentReader) {
            this.binding.contentWrapper.removeAllViews();
            LinearLayout contentWrapper = this.binding.contentWrapper;
            Intrinsics.checkNotNullExpressionValue(contentWrapper, "contentWrapper");
            isNotAttached.setPaddingRes$default(contentWrapper, null, null, null, Integer.valueOf(R.dimen.CommonMargin8), 7, null);
            for (final VMMultiDocumentReader.DocumentEntry documentEntry : ((VMMultiDocumentReader) component).getDocuments()) {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context);
                this.binding.contentWrapper.addView(cellSelectionDetailed);
                CellSelectionDetailed.showChevron$default(cellSelectionDetailed, false, 1, null);
                cellSelectionDetailed.setText(MfS.INSTANCE.smithers(documentEntry.getLabelKey(), new MfSParam[0]));
                cellSelectionDetailed.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        MultiDocumentReaderComponent.setupComponent$lambda$1$lambda$0(MultiDocumentReaderComponent.this, documentEntry, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupComponent$lambda$1$lambda$0(MultiDocumentReaderComponent multiDocumentReaderComponent, VMMultiDocumentReader.DocumentEntry documentEntry, View view) {
        multiDocumentReaderComponent.preloadPdf(MfS.INSTANCE.smithers(documentEntry.getLabelKey(), new MfSParam[0]), documentEntry.getPath(), documentEntry.getFilename());
    }

    private final void preloadPdf(final String title, final String pdfPath, final String filename) {
        loadPdfContract(getParent(), pdfPath, new Function1() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit preloadPdf$lambda$2;
                preloadPdf$lambda$2 = MultiDocumentReaderComponent.preloadPdf$lambda$2(MultiDocumentReaderComponent.this, title, filename, pdfPath, (File) obj);
                return preloadPdf$lambda$2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit preloadPdf$lambda$2(MultiDocumentReaderComponent multiDocumentReaderComponent, String str, String str2, String str3, File file) {
        if (file == null) {
            return Unit.INSTANCE;
        }
        DocumentReaderPreviewActivity.Companion companion = DocumentReaderPreviewActivity.INSTANCE;
        Context context = multiDocumentReaderComponent.itemView.getContext();
        String absolutePath = file.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        companion.launch(context, str, absolutePath, str2, str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadPdfContract$default(MultiDocumentReaderComponent multiDocumentReaderComponent, MultiComponentPageDelegate multiComponentPageDelegate, String str, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function1 = null;
        }
        multiDocumentReaderComponent.loadPdfContract(multiComponentPageDelegate, str, function1);
    }

    private final void loadPdfContract(final MultiComponentPageDelegate parent, String pdfPath, final Function1<? super File, Unit> onComplete) {
        final Context context = parent.getPageFragment().getContext();
        if (context == null) {
            return;
        }
        parent.setLoading(true);
        Datamanager.genericGET$default(this.datamanager, parent.getPageActivity(), (Map) null, pdfPath, new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$loadPdfContract$1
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

    /* compiled from: MultiDocumentReaderComponent.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0002\b\tB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent$DocumentReaderPreviewActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "DocumentReaderPreviewFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class DocumentReaderPreviewActivity extends MfAbsPinActivity {
        private static final String PARAM_IN_FILE_PATH = "PARAM_IN_FILE_PATH";
        private static final String PARAM_OUT_FILE_NAME = "PARAM_OUT_FILE_NAME";
        private static final String PARAM_OUT_FILE_URL = "PARAM_OUT_FILE_URL";
        private static final String PARAM_TITLE = "PARAM_TITLE";

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: MultiDocumentReaderComponent.kt */
        @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J2\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent$DocumentReaderPreviewActivity$Companion;", "", "<init>", "()V", "PARAM_TITLE", "", DocumentReaderPreviewActivity.PARAM_IN_FILE_PATH, DocumentReaderPreviewActivity.PARAM_OUT_FILE_NAME, DocumentReaderPreviewActivity.PARAM_OUT_FILE_URL, "launch", "", "context", "Landroid/content/Context;", "title", "inFilePath", "outFileName", "outFileUrl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final void launch(Context context, String title, String inFilePath, String outFileName, String outFileUrl) {
                Intrinsics.checkNotNullParameter(title, "title");
                Intrinsics.checkNotNullParameter(inFilePath, "inFilePath");
                Intrinsics.checkNotNullParameter(outFileName, "outFileName");
                if (context == null) {
                    return;
                }
                context.startActivity(new Intent(context, (Class<?>) DocumentReaderPreviewActivity.class).putExtra("PARAM_TITLE", title).putExtra(DocumentReaderPreviewActivity.PARAM_IN_FILE_PATH, inFilePath).putExtra(DocumentReaderPreviewActivity.PARAM_OUT_FILE_NAME, outFileName).putExtra(DocumentReaderPreviewActivity.PARAM_OUT_FILE_URL, outFileUrl));
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        public void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, DocumentReaderPreviewFragment.INSTANCE.newInstance(getIntent().getStringExtra("PARAM_TITLE"), getIntent().getStringExtra(PARAM_IN_FILE_PATH), getIntent().getStringExtra(PARAM_OUT_FILE_NAME), getIntent().getStringExtra(PARAM_OUT_FILE_URL))).commitAllowingStateLoss();
        }

        /* compiled from: MultiDocumentReaderComponent.kt */
        @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0002R\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00050\u00050\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "pdfUrl", "", "getPdfUrl", "()Ljava/lang/String;", "pdfUrl$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getPdf", "", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final class DocumentReaderPreviewFragment extends MfAbsFragment {

            /* renamed from: pdfUrl$delegate, reason: from kotlin metadata */
            private final Lazy pdfUrl = LazyKt.lazy(new Function0() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    String pdfUrl_delegate$lambda$0;
                    pdfUrl_delegate$lambda$0 = MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.pdfUrl_delegate$lambda$0(MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.this);
                    return pdfUrl_delegate$lambda$0;
                }
            });
            private final ActivityResultLauncher<String> requestPermissionLauncher;

            /* renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            public static final int $stable = 8;

            public DocumentReaderPreviewFragment() {
                ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment$$ExternalSyntheticLambda2
                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Object obj) {
                        MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.requestPermissionLauncher$lambda$1(MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.this, (Boolean) obj);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
                this.requestPermissionLauncher = registerForActivityResult;
            }

            /* compiled from: MultiDocumentReaderComponent.kt */
            @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J.\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/wizard/components/MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment;", "title", "", "inFilePath", "outFileName", "outFileUrl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes11.dex */
            public static final class Companion {
                public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                private Companion() {
                }

                public final DocumentReaderPreviewFragment newInstance(String title, String inFilePath, String outFileName, String outFileUrl) {
                    Bundle bundle = new Bundle();
                    bundle.putString("PARAM_TITLE", title);
                    bundle.putString(DocumentReaderPreviewActivity.PARAM_IN_FILE_PATH, inFilePath);
                    bundle.putString(DocumentReaderPreviewActivity.PARAM_OUT_FILE_NAME, outFileName);
                    bundle.putString(DocumentReaderPreviewActivity.PARAM_OUT_FILE_URL, outFileUrl);
                    DocumentReaderPreviewFragment documentReaderPreviewFragment = new DocumentReaderPreviewFragment();
                    documentReaderPreviewFragment.setArguments(bundle);
                    return documentReaderPreviewFragment;
                }
            }

            private final String getPdfUrl() {
                return (String) this.pdfUrl.getValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final String pdfUrl_delegate$lambda$0(DocumentReaderPreviewFragment documentReaderPreviewFragment) {
                Bundle arguments = documentReaderPreviewFragment.getArguments();
                if (arguments != null) {
                    return arguments.getString(DocumentReaderPreviewActivity.PARAM_OUT_FILE_URL);
                }
                return null;
            }

            @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
            public TrackableScreen getTrackableScreen() {
                return TrackableScreen.UnknownScreen;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void requestPermissionLauncher$lambda$1(DocumentReaderPreviewFragment documentReaderPreviewFragment, Boolean isGranted) {
                Intrinsics.checkNotNullParameter(isGranted, "isGranted");
                if (isGranted.booleanValue()) {
                    documentReaderPreviewFragment.getPdf();
                    return;
                }
                PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
                Context requireContext = documentReaderPreviewFragment.requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                companion.showRationaleForWriteExternalStorage(requireContext);
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
                String str;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                WizardDocumentReaderPreviewActivityBinding inflate = WizardDocumentReaderPreviewActivityBinding.inflate(inflater, container, false);
                Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
                LinearLayout root = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                onInflateView(root);
                DocumentReaderPreviewFragment documentReaderPreviewFragment = this;
                Bundle arguments = getArguments();
                MfAbsFragment.setupToolbar$default(documentReaderPreviewFragment, arguments != null ? arguments.getString("PARAM_TITLE") : null, false, 2, null);
                Toolbar toolbar = getToolbar();
                if (toolbar != null) {
                    toolbar.getMenu().clear();
                    toolbar.inflateMenu(R.menu.wizard_document_reader_preview_menu);
                    MenuItem findItem = toolbar.getMenu().findItem(R.id.action_download);
                    findItem.setTitle(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13904getGenericCtaDownloadJxLJQgU(), new MfSParam[0]));
                    HugeIcons icon = HugeIcons.INSTANCE.getIcon("download-square-02");
                    Context context = toolbar.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, false, (Integer) null, false, 62, (Object) null));
                    findItem.setVisible(getPdfUrl() != null);
                    toolbar.setOnMenuItemClickListener(new Toolbar.OnMenuItemClickListener() { // from class: com.moneyfarm.sections.wizard.components.MultiDocumentReaderComponent$DocumentReaderPreviewActivity$DocumentReaderPreviewFragment$$ExternalSyntheticLambda0
                        @Override // androidx.appcompat.widget.Toolbar.OnMenuItemClickListener
                        public final boolean onMenuItemClick(MenuItem menuItem) {
                            boolean onCreateView$lambda$4$lambda$3;
                            onCreateView$lambda$4$lambda$3 = MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.onCreateView$lambda$4$lambda$3(MultiDocumentReaderComponent.DocumentReaderPreviewActivity.DocumentReaderPreviewFragment.this, menuItem);
                            return onCreateView$lambda$4$lambda$3;
                        }
                    });
                }
                PDFView pDFView = inflate.documentReaderPDFView;
                Bundle arguments2 = getArguments();
                if (arguments2 == null || (str = arguments2.getString(DocumentReaderPreviewActivity.PARAM_IN_FILE_PATH)) == null) {
                    str = "";
                }
                pDFView.fromFile(str).show();
                LinearLayout root2 = inflate.getRoot();
                Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                return root2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean onCreateView$lambda$4$lambda$3(DocumentReaderPreviewFragment documentReaderPreviewFragment, MenuItem menuItem) {
                if (menuItem.getItemId() != R.id.action_download) {
                    return false;
                }
                documentReaderPreviewFragment.getPdf();
                return true;
            }

            private final void getPdf() {
                String pdfUrl;
                FragmentActivity activity = getActivity();
                if (activity == null || (pdfUrl = getPdfUrl()) == null) {
                    return;
                }
                Bundle arguments = getArguments();
                String string = arguments != null ? arguments.getString(DocumentReaderPreviewActivity.PARAM_OUT_FILE_NAME) : null;
                String str = string;
                if (str == null || StringsKt.isBlank(str)) {
                    string = null;
                }
                if (string == null) {
                    string = isNotAttached.toFileName$default(pdfUrl, null, 1, null);
                    if (!StringsKt.endsWith$default(string, ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION, false, 2, (Object) null)) {
                        string = string + ForeignTaxFormRepositoryImpl.W8_BEN_FILE_EXTENSION;
                    }
                }
                FragmentActivity fragmentActivity = activity;
                if (!PermissionUtils.INSTANCE.canWriteExternalStorage(fragmentActivity)) {
                    PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, this.requestPermissionLauncher);
                    return;
                }
                CommonUtils.INSTANCE.download(fragmentActivity, "https://api.moneyfarm.com/" + pdfUrl, string);
            }
        }
    }
}
