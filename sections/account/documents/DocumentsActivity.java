package com.moneyfarm.sections.account.documents;

import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.MfAbsPinActivity;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.core.utils.PermissionUtils;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.ScreenDocumentsBinding;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.account.documents.DocumentsActivity;
import com.moneyfarm.sections.account.documents.DocumentsUIModel;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.HeaderSection;
import com.moneyfarm.ui.SelectionDetailedView;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailed;
import defpackage.TYPE_HEADER;
import defpackage.isNotAttached;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import okhttp3.ResponseBody;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.viewmodel.GetViewModelKt;

/* compiled from: DocumentsActivity.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \b2\u00020\u0001:\u0003\b\t\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0014¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity;", "Lcom/moneyfarm/MfAbsPinActivity;", "<init>", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "ViewHolderType", "DocumentsFragment", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DocumentsActivity extends MfAbsPinActivity {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: DocumentsActivity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$Companion;", "", "<init>", "()V", "launch", "", "context", "Landroid/content/Context;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void launch(Context context) {
            if (context != null) {
                context.startActivity(new Intent(context, (Class<?>) DocumentsActivity.class));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DocumentsActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$ViewHolderType;", "", "<init>", "(Ljava/lang/String;I)V", "Header", "Document", "Placeholder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class ViewHolderType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ViewHolderType[] $VALUES;
        public static final ViewHolderType Header = new ViewHolderType("Header", 0);
        public static final ViewHolderType Document = new ViewHolderType("Document", 1);
        public static final ViewHolderType Placeholder = new ViewHolderType("Placeholder", 2);

        private static final /* synthetic */ ViewHolderType[] $values() {
            return new ViewHolderType[]{Header, Document, Placeholder};
        }

        public static EnumEntries<ViewHolderType> getEntries() {
            return $ENTRIES;
        }

        public static ViewHolderType valueOf(String str) {
            return (ViewHolderType) Enum.valueOf(ViewHolderType.class, str);
        }

        public static ViewHolderType[] values() {
            return (ViewHolderType[]) $VALUES.clone();
        }

        private ViewHolderType(String str, int i) {
        }

        static {
            ViewHolderType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.moneyfarm.MfAbsPinActivity, com.moneyfarm.MfAbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getSupportFragmentManager().beginTransaction().replace(R.id.mainContent, DocumentsFragment.INSTANCE.newInstance()).commitAllowingStateLoss();
    }

    /* compiled from: DocumentsActivity.kt */
    @Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 32\u00020\u0001:\u00043456B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u000bH\u0016J$\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u001a\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020 2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0012\u0010*\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010 H\u0002J\u0012\u0010+\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010\u001aH\u0002J\u0018\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u0010,\u001a\u00020\u001aH\u0002J\"\u00101\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020(02H\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment;", "Lcom/moneyfarm/MfAbsFragment;", "<init>", "()V", "mDocumentsViewModel", "Lcom/moneyfarm/sections/account/documents/DocumentsViewModel;", "getMDocumentsViewModel", "()Lcom/moneyfarm/sections/account/documents/DocumentsViewModel;", "mDocumentsViewModel$delegate", "Lkotlin/Lazy;", "getTrackableScreen", "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "documents", "", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel;", "adapter", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/ScreenDocumentsBinding;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getDatamanager", "()Lcom/moneyfarm/core/Datamanager;", "datamanager$delegate", "pendingRequestForDocument", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Document;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "update", "getDocumentFile", "document", "getFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "initAdapter", "Lkotlin/Function1;", "Companion", "ViewHolderHeader", "ViewHolderDocument", "ViewHolderPlaceholder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class DocumentsFragment extends MfAbsFragment {
        private final RecyclerView.Adapter<RecyclerView.ViewHolder> adapter;
        private ScreenDocumentsBinding binding;

        /* renamed from: datamanager$delegate, reason: from kotlin metadata */
        private final Lazy datamanager;
        private final List<DocumentsUIModel> documents;

        /* renamed from: mDocumentsViewModel$delegate, reason: from kotlin metadata */
        private final Lazy mDocumentsViewModel;
        private DocumentsUIModel.Document pendingRequestForDocument;
        private final ActivityResultLauncher<String> requestPermissionLauncher;

        /* renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* JADX WARN: Multi-variable type inference failed */
        public DocumentsFragment() {
            final DocumentsFragment documentsFragment = this;
            final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$special$$inlined$viewModel$default$1
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
            final Qualifier qualifier = null;
            final Function0 function02 = null;
            final Function0 function03 = null;
            this.mDocumentsViewModel = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<DocumentsViewModel>() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$special$$inlined$viewModel$default$2
                /* JADX WARN: Can't rename method to resolve collision */
                /* JADX WARN: Type inference failed for: r0v4, types: [com.moneyfarm.sections.account.documents.DocumentsViewModel, androidx.lifecycle.ViewModel] */
                @Override // kotlin.jvm.functions.Function0
                public final DocumentsViewModel invoke() {
                    CreationExtras defaultViewModelCreationExtras;
                    Fragment fragment = Fragment.this;
                    Qualifier qualifier2 = qualifier;
                    Function0 function04 = function0;
                    Function0 function05 = function02;
                    Function0 function06 = function03;
                    ViewModelStore viewModelStore = ((ViewModelStoreOwner) function04.invoke()).getViewModelStore();
                    if (function05 == null || (defaultViewModelCreationExtras = (CreationExtras) function05.invoke()) == null) {
                        defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                        Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "<get-defaultViewModelCreationExtras>(...)");
                    }
                    return GetViewModelKt.resolveViewModel$default(Reflection.getOrCreateKotlinClass(DocumentsViewModel.class), viewModelStore, null, defaultViewModelCreationExtras, qualifier2, AndroidKoinScopeExtKt.getKoinScope(fragment), function06, 4, null);
                }
            });
            this.documents = new ArrayList();
            this.adapter = initAdapter(new DocumentsActivity$DocumentsFragment$adapter$1(this));
            final DocumentsFragment documentsFragment2 = this;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            final Qualifier qualifier2 = null;
            final Object[] objArr = 0 == true ? 1 : 0;
            this.datamanager = LazyKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<Datamanager>() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$special$$inlined$inject$default$1
                /* JADX WARN: Type inference failed for: r0v2, types: [com.moneyfarm.core.Datamanager, java.lang.Object] */
                @Override // kotlin.jvm.functions.Function0
                public final Datamanager invoke() {
                    ComponentCallbacks componentCallbacks = documentsFragment2;
                    return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(Datamanager.class), qualifier2, objArr);
                }
            });
            ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$$ExternalSyntheticLambda1
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    DocumentsActivity.DocumentsFragment.requestPermissionLauncher$lambda$0(DocumentsActivity.DocumentsFragment.this, (Boolean) obj);
                }
            });
            Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
            this.requestPermissionLauncher = registerForActivityResult;
        }

        /* compiled from: DocumentsActivity.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment$Companion;", "", "<init>", "()V", "newInstance", "Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final DocumentsFragment newInstance() {
                Bundle bundle = new Bundle();
                DocumentsFragment documentsFragment = new DocumentsFragment();
                documentsFragment.setArguments(bundle);
                return documentsFragment;
            }
        }

        private final DocumentsViewModel getMDocumentsViewModel() {
            return (DocumentsViewModel) this.mDocumentsViewModel.getValue();
        }

        @Override // com.moneyfarm.core.facilities.tracking.ITrackableScreen
        public TrackableScreen getTrackableScreen() {
            return TrackableScreen.AccountDocuments;
        }

        private final Datamanager getDatamanager() {
            return (Datamanager) this.datamanager.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void requestPermissionLauncher$lambda$0(DocumentsFragment documentsFragment, Boolean isGranted) {
            Intrinsics.checkNotNullParameter(isGranted, "isGranted");
            if (isGranted.booleanValue()) {
                documentsFragment.getDocumentFile(documentsFragment.pendingRequestForDocument);
                return;
            }
            PermissionUtils.Companion companion = PermissionUtils.INSTANCE;
            Context requireContext = documentsFragment.requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            companion.showRationaleForWriteExternalStorage(requireContext);
        }

        @Override // androidx.fragment.app.Fragment
        public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(inflater, "inflater");
            ScreenDocumentsBinding inflate = ScreenDocumentsBinding.inflate(inflater, container, false);
            Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
            this.binding = inflate;
            ScreenDocumentsBinding screenDocumentsBinding = null;
            if (inflate == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                inflate = null;
            }
            LinearLayout root = inflate.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            View onInflateView = onInflateView(root);
            MfAbsFragment.setupToolbar$default(this, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m12745getAccountDocumentsTitleJxLJQgU(), new MfSParam[0]), false, 2, null);
            ScreenDocumentsBinding screenDocumentsBinding2 = this.binding;
            if (screenDocumentsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                screenDocumentsBinding2 = null;
            }
            screenDocumentsBinding2.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
            ScreenDocumentsBinding screenDocumentsBinding3 = this.binding;
            if (screenDocumentsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                screenDocumentsBinding = screenDocumentsBinding3;
            }
            screenDocumentsBinding.recyclerView.setAdapter(this.adapter);
            return onInflateView;
        }

        @Override // androidx.fragment.app.Fragment
        public void onViewCreated(final View view, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(view, "view");
            super.onViewCreated(view, savedInstanceState);
            getMDocumentsViewModel().getDocuments();
            getMDocumentsViewModel().getDocumentsLiveData().observe(getViewLifecycleOwner(), new DocumentsActivity$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onViewCreated$lambda$1;
                    onViewCreated$lambda$1 = DocumentsActivity.DocumentsFragment.onViewCreated$lambda$1(DocumentsActivity.DocumentsFragment.this, view, (LiveDataResult) obj);
                    return onViewCreated$lambda$1;
                }
            }));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onViewCreated$lambda$1(DocumentsFragment documentsFragment, View view, LiveDataResult liveDataResult) {
            if (liveDataResult instanceof LiveDataResult.Loading) {
                documentsFragment.setLoading(true);
            } else if (liveDataResult instanceof LiveDataResult.Success) {
                documentsFragment.documents.addAll((Collection) ((LiveDataResult.Success) liveDataResult).getData());
                documentsFragment.update(view);
            } else if (liveDataResult instanceof LiveDataResult.ErrorException) {
                MfAlertUtils.INSTANCE.showError(documentsFragment.requireContext(), MfErrorEntity.EmptyError.INSTANCE);
                documentsFragment.setLoading(false);
            } else {
                if (!(liveDataResult instanceof LiveDataResult.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                MfAlertUtils.INSTANCE.showError(documentsFragment.requireContext(), ((LiveDataResult.Failure) liveDataResult).getErr());
                documentsFragment.setLoading(false);
            }
            return Unit.INSTANCE;
        }

        private final void update(View view) {
            if (view == null) {
                return;
            }
            setLoading(false);
            this.adapter.notifyDataSetChanged();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void getDocumentFile(DocumentsUIModel.Document document) {
            final FragmentActivity activity;
            if (document == null || (activity = getActivity()) == null) {
                return;
            }
            CommonUtils.INSTANCE.closeKeyboard(getView());
            FragmentActivity fragmentActivity = activity;
            if (!PermissionUtils.INSTANCE.canWriteExternalStorage(fragmentActivity)) {
                this.pendingRequestForDocument = document;
                PermissionUtils.INSTANCE.requestPermissionWriteExternalStorage(activity, this.requestPermissionLauncher);
                return;
            }
            this.pendingRequestForDocument = null;
            final File file = getFile(fragmentActivity, document);
            final Uri fileProviderUri = isNotAttached.getFileProviderUri(fragmentActivity, file);
            setLoading(true);
            getDatamanager().getDocumentFile(activity, document.getUrl(), new MfClientManager.MFCallback<ResponseBody>() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$getDocumentFile$1
                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onResponse(ResponseBody response) {
                    DocumentsActivity.DocumentsFragment.this.setLoading(false);
                    if (response == null) {
                        return;
                    }
                    CommonUtils.INSTANCE.writeFile(file, response.byteStream());
                    if (file.exists()) {
                        CommonUtils.INSTANCE.startActivityPDF(activity, fileProviderUri);
                    }
                }

                @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
                public void onFailure(MfError error) {
                    DocumentsActivity.DocumentsFragment.this.setLoading(false);
                }
            });
        }

        private final File getFile(Context context, DocumentsUIModel.Document document) {
            return CommonUtils.INSTANCE.getPublicDownloadsDirFile(context, document.getFilename());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DocumentsActivity.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment$ViewHolderHeader;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Header;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ViewHolderHeader extends RecyclerView.ViewHolder {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolderHeader(View v) {
                super(v);
                Intrinsics.checkNotNullParameter(v, "v");
            }

            public final void setItem(DocumentsUIModel.Header item) {
                Intrinsics.checkNotNullParameter(item, "item");
                View view = this.itemView;
                HeaderSection headerSection = view instanceof HeaderSection ? (HeaderSection) view : null;
                if (headerSection != null) {
                    headerSection.setTitle(item.getText());
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DocumentsActivity.kt */
        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment$ViewHolderDocument;", "Lcom/moneyfarm/ui/common/ViewHolderCellSelectionDetailed;", "v", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "getDocumentFile", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Document;", "", "<init>", "(Lcom/moneyfarm/ui/CellSelectionDetailed;Lkotlin/jvm/functions/Function1;)V", "getGetDocumentFile", "()Lkotlin/jvm/functions/Function1;", "setItem", "item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ViewHolderDocument extends ViewHolderCellSelectionDetailed {
            private final Function1<DocumentsUIModel.Document, Unit> getDocumentFile;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public ViewHolderDocument(CellSelectionDetailed v, Function1<? super DocumentsUIModel.Document, Unit> getDocumentFile) {
                super(v);
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(getDocumentFile, "getDocumentFile");
                this.getDocumentFile = getDocumentFile;
            }

            public final Function1<DocumentsUIModel.Document, Unit> getGetDocumentFile() {
                return this.getDocumentFile;
            }

            public final void setItem(DocumentsUIModel.Document item) {
                Intrinsics.checkNotNullParameter(item, "item");
                super.setItem(new DocumentsActivity$DocumentsFragment$ViewHolderDocument$setItem$1(item, this));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* compiled from: DocumentsActivity.kt */
        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, d2 = {"Lcom/moneyfarm/sections/account/documents/DocumentsActivity$DocumentsFragment$ViewHolderPlaceholder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "v", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "setItem", "", "item", "Lcom/moneyfarm/sections/account/documents/DocumentsUIModel$Placeholder;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final class ViewHolderPlaceholder extends RecyclerView.ViewHolder {
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolderPlaceholder(View v) {
                super(v);
                Intrinsics.checkNotNullParameter(v, "v");
                TYPE_HEADER.setRecyclerViewLayoutParams(v);
                isNotAttached.setupMargins$default(v, Integer.valueOf(com.moneyfarm.designSystem.R.dimen.CommonMargin16), null, Integer.valueOf(com.moneyfarm.designSystem.R.dimen.CommonMargin16), null, 10, null);
            }

            public final void setItem(DocumentsUIModel.Placeholder item) {
                Intrinsics.checkNotNullParameter(item, "item");
                View view = this.itemView;
                SelectionDetailedView selectionDetailedView = view instanceof SelectionDetailedView ? (SelectionDetailedView) view : null;
                if (selectionDetailedView != null) {
                    SelectionDetailedView.setText$default(selectionDetailedView, item.getText(), null, null, 6, null);
                }
            }
        }

        private final RecyclerView.Adapter<RecyclerView.ViewHolder> initAdapter(final Function1<? super DocumentsUIModel.Document, Unit> getDocumentFile) {
            return new RecyclerView.Adapter<RecyclerView.ViewHolder>() { // from class: com.moneyfarm.sections.account.documents.DocumentsActivity$DocumentsFragment$initAdapter$1

                /* compiled from: DocumentsActivity.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[DocumentsActivity.ViewHolderType.values().length];
                        try {
                            iArr[DocumentsActivity.ViewHolderType.Header.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DocumentsActivity.ViewHolderType.Document.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[DocumentsActivity.ViewHolderType.Placeholder.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                /* renamed from: getItemCount */
                public int getGlobalSize() {
                    List list;
                    list = DocumentsActivity.DocumentsFragment.this.documents;
                    return list.size();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public int getItemViewType(int position) {
                    List list;
                    list = DocumentsActivity.DocumentsFragment.this.documents;
                    DocumentsUIModel documentsUIModel = (DocumentsUIModel) CollectionsKt.getOrNull(list, position);
                    if (documentsUIModel instanceof DocumentsUIModel.Header) {
                        return DocumentsActivity.ViewHolderType.Header.ordinal();
                    }
                    if (documentsUIModel instanceof DocumentsUIModel.Document) {
                        return DocumentsActivity.ViewHolderType.Document.ordinal();
                    }
                    if (documentsUIModel instanceof DocumentsUIModel.Placeholder) {
                        return DocumentsActivity.ViewHolderType.Placeholder.ordinal();
                    }
                    if (documentsUIModel != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw new IllegalStateException("Not supported");
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    int i = WhenMappings.$EnumSwitchMapping$0[((DocumentsActivity.ViewHolderType) DocumentsActivity.ViewHolderType.getEntries().get(viewType)).ordinal()];
                    if (i == 1) {
                        Context context = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        return new DocumentsActivity.DocumentsFragment.ViewHolderHeader(new HeaderSection(context));
                    }
                    if (i == 2) {
                        Context context2 = parent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        return new DocumentsActivity.DocumentsFragment.ViewHolderDocument(new CellSelectionDetailed(context2), getDocumentFile);
                    }
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Context context3 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    return new DocumentsActivity.DocumentsFragment.ViewHolderPlaceholder(new SelectionDetailedView(context3, null, 0, 6, null));
                }

                @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
                    List list;
                    List list2;
                    List list3;
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    if (holder instanceof DocumentsActivity.DocumentsFragment.ViewHolderHeader) {
                        list3 = DocumentsActivity.DocumentsFragment.this.documents;
                        Object obj = list3.get(position);
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.moneyfarm.sections.account.documents.DocumentsUIModel.Header");
                        ((DocumentsActivity.DocumentsFragment.ViewHolderHeader) holder).setItem((DocumentsUIModel.Header) obj);
                        return;
                    }
                    if (holder instanceof DocumentsActivity.DocumentsFragment.ViewHolderDocument) {
                        list2 = DocumentsActivity.DocumentsFragment.this.documents;
                        Object obj2 = list2.get(position);
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.moneyfarm.sections.account.documents.DocumentsUIModel.Document");
                        ((DocumentsActivity.DocumentsFragment.ViewHolderDocument) holder).setItem((DocumentsUIModel.Document) obj2);
                        return;
                    }
                    if (holder instanceof DocumentsActivity.DocumentsFragment.ViewHolderPlaceholder) {
                        list = DocumentsActivity.DocumentsFragment.this.documents;
                        Object obj3 = list.get(position);
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.moneyfarm.sections.account.documents.DocumentsUIModel.Placeholder");
                        ((DocumentsActivity.DocumentsFragment.ViewHolderPlaceholder) holder).setItem((DocumentsUIModel.Placeholder) obj3);
                    }
                }
            };
        }
    }
}
