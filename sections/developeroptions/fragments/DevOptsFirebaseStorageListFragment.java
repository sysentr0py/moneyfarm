package com.moneyfarm.sections.developeroptions.fragments;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageKt;
import com.google.firebase.storage.StorageReference;
import com.moneyfarm.R;
import com.moneyfarm.sections.developeroptions.DeveloperOptionsActivity;
import com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment;
import com.moneyfarm.ui.CellSelectionDetailed;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: DevOptsFirebaseStorageListFragment.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0003\u0017\u0018\u0019B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u001a\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment;", "Landroidx/fragment/app/Fragment;", "mode", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$Mode;", "<init>", "(Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$Mode;)V", "getMode", "()Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$Mode;", "mAdapter", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter;", "mStorage", "Lcom/google/firebase/storage/FirebaseStorage;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "Companion", "Mode", "FirebaseStorageAdapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class DevOptsFirebaseStorageListFragment extends Fragment {
    public static final String FIREBASE_CONTENT_URL = "FirebaseContentUrl";
    private final FirebaseStorageAdapter mAdapter;
    private final FirebaseStorage mStorage;
    private final Mode mode;
    public static final int $stable = 8;

    public DevOptsFirebaseStorageListFragment(Mode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        this.mode = mode;
        this.mAdapter = new FirebaseStorageAdapter(mode.getCallback());
        this.mStorage = StorageKt.storage(Firebase.INSTANCE, "gs://moneyfarm-app-beta.appspot.com");
    }

    public final Mode getMode() {
        return this.mode;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: DevOptsFirebaseStorageListFragment.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B;\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R#\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$Mode;", "", "dirName", "", "fileExt", "devOptsMode", "Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "callback", "Lkotlin/Function2;", "Landroid/content/Context;", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;Lkotlin/jvm/functions/Function2;)V", "getDirName", "()Ljava/lang/String;", "getFileExt", "getDevOptsMode", "()Lcom/moneyfarm/sections/developeroptions/DeveloperOptionsActivity$Mode;", "getCallback", "()Lkotlin/jvm/functions/Function2;", "Charts", "Lottie", "Svg", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Mode {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ Mode[] $VALUES;
        public static final Mode Charts = new Mode("Charts", 0, "Charts", ".json", DeveloperOptionsActivity.Mode.ChartsViewer, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$Mode$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$0;
                _init_$lambda$0 = DevOptsFirebaseStorageListFragment.Mode._init_$lambda$0((Context) obj, (String) obj2);
                return _init_$lambda$0;
            }
        });
        public static final Mode Lottie = new Mode("Lottie", 1, "Lottie", ".json", DeveloperOptionsActivity.Mode.LottieViewer, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$Mode$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$1;
                _init_$lambda$1 = DevOptsFirebaseStorageListFragment.Mode._init_$lambda$1((Context) obj, (String) obj2);
                return _init_$lambda$1;
            }
        });
        public static final Mode Svg = new Mode("Svg", 2, "SVG", ".svg", DeveloperOptionsActivity.Mode.SvgViewer, new Function2() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$Mode$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit _init_$lambda$2;
                _init_$lambda$2 = DevOptsFirebaseStorageListFragment.Mode._init_$lambda$2((Context) obj, (String) obj2);
                return _init_$lambda$2;
            }
        });
        private final Function2<Context, String, Unit> callback;
        private final DeveloperOptionsActivity.Mode devOptsMode;
        private final String dirName;
        private final String fileExt;

        private static final /* synthetic */ Mode[] $values() {
            return new Mode[]{Charts, Lottie, Svg};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        private Mode(String str, int i, String str2, String str3, DeveloperOptionsActivity.Mode mode, Function2 function2) {
            this.dirName = str2;
            this.fileExt = str3;
            this.devOptsMode = mode;
            this.callback = function2;
        }

        public final Function2<Context, String, Unit> getCallback() {
            return this.callback;
        }

        public final DeveloperOptionsActivity.Mode getDevOptsMode() {
            return this.devOptsMode;
        }

        public final String getDirName() {
            return this.dirName;
        }

        public final String getFileExt() {
            return this.fileExt;
        }

        static {
            Mode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$0(Context context, String uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Bundle bundle = new Bundle();
            bundle.putString(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL, uri);
            DeveloperOptionsActivity.INSTANCE.launch(context, DeveloperOptionsActivity.Mode.ChartsViewerDetail, bundle);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(Context context, String uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Bundle bundle = new Bundle();
            bundle.putString(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL, uri);
            DeveloperOptionsActivity.INSTANCE.launch(context, DeveloperOptionsActivity.Mode.LottieViewerDetail, bundle);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(Context context, String uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Bundle bundle = new Bundle();
            bundle.putString(DevOptsFirebaseStorageListFragment.FIREBASE_CONTENT_URL, uri);
            DeveloperOptionsActivity.INSTANCE.launch(context, DeveloperOptionsActivity.Mode.SvgViewerDetail, bundle);
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        DeveloperOptionsActivity.Mode devOptsMode = this.mode.getDevOptsMode();
        RecyclerView recyclerView = new RecyclerView(inflater.getContext());
        recyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        recyclerView.setLayoutManager(new LinearLayoutManager(inflater.getContext(), 1, false));
        recyclerView.setPadding(0, recyclerView.getContext().getResources().getDimensionPixelSize(R.dimen.CommonMargin16), 0, 0);
        recyclerView.setAdapter(this.mAdapter);
        Unit unit = Unit.INSTANCE;
        return DeveloperOptionsActivity.INSTANCE.setupView(this, devOptsMode, inflater, container, recyclerView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Task<ListResult> listAll = this.mStorage.getReference().child(this.mode.getDirName()).listAll();
        final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit onViewCreated$lambda$2;
                onViewCreated$lambda$2 = DevOptsFirebaseStorageListFragment.onViewCreated$lambda$2(DevOptsFirebaseStorageListFragment.this, (ListResult) obj);
                return onViewCreated$lambda$2;
            }
        };
        listAll.addOnSuccessListener(new OnSuccessListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$$ExternalSyntheticLambda1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                Function1.this.invoke(obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$$ExternalSyntheticLambda2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                DevOptsFirebaseStorageListFragment.onViewCreated$lambda$4(DevOptsFirebaseStorageListFragment.this, exc);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$2(DevOptsFirebaseStorageListFragment devOptsFirebaseStorageListFragment, ListResult listResult) {
        FirebaseStorageAdapter firebaseStorageAdapter = devOptsFirebaseStorageListFragment.mAdapter;
        List<StorageReference> items = listResult.getItems();
        Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : items) {
            String name = ((StorageReference) obj).getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.endsWith$default(name, devOptsFirebaseStorageListFragment.mode.getFileExt(), false, 2, (Object) null)) {
                arrayList.add(obj);
            }
        }
        firebaseStorageAdapter.submitList(arrayList);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onViewCreated$lambda$4(DevOptsFirebaseStorageListFragment devOptsFirebaseStorageListFragment, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Toast.makeText(devOptsFirebaseStorageListFragment.requireContext(), it.getMessage(), 1).show();
    }

    /* compiled from: DevOptsFirebaseStorageListFragment.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u0002\u0012\b\u0012\u00060\u0003R\u00020\u00000\u0001:\u0001\u0017B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000f\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u001c\u0010\u0014\u001a\u00020\b2\n\u0010\u0015\u001a\u00060\u0003R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0013H\u0016R \u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/google/firebase/storage/StorageReference;", "Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter$ReferenceViewHolder;", "callback", "Lkotlin/Function2;", "Landroid/content/Context;", "", "", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "items", "", "getItems", "()Ljava/util/List;", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "ReferenceViewHolder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class FirebaseStorageAdapter extends ListAdapter<StorageReference, ReferenceViewHolder> {
        public static final int $stable = 8;
        private final Function2<Context, String, Unit> callback;
        private final List<StorageReference> items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FirebaseStorageAdapter(Function2<? super Context, ? super String, Unit> callback) {
            super(new DiffUtil.ItemCallback<StorageReference>() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment.FirebaseStorageAdapter.1
                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public boolean areItemsTheSame(StorageReference oldItem, StorageReference newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem.getName(), newItem.getName());
                }

                @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
                public boolean areContentsTheSame(StorageReference oldItem, StorageReference newItem) {
                    Intrinsics.checkNotNullParameter(oldItem, "oldItem");
                    Intrinsics.checkNotNullParameter(newItem, "newItem");
                    return Intrinsics.areEqual(oldItem.getName(), newItem.getName());
                }
            });
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.callback = callback;
            this.items = new ArrayList();
        }

        public final List<StorageReference> getItems() {
            return this.items;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public ReferenceViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ReferenceViewHolder(this, new CellSelectionDetailed(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(ReferenceViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            holder.render(getItem(position), this.callback);
        }

        /* compiled from: DevOptsFirebaseStorageListFragment.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter$ReferenceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "cell", "Lcom/moneyfarm/ui/CellSelectionDetailed;", "<init>", "(Lcom/moneyfarm/sections/developeroptions/fragments/DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter;Lcom/moneyfarm/ui/CellSelectionDetailed;)V", "render", "", "item", "Lcom/google/firebase/storage/StorageReference;", "callback", "Lkotlin/Function2;", "Landroid/content/Context;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public final class ReferenceViewHolder extends RecyclerView.ViewHolder {
            private final CellSelectionDetailed cell;
            final /* synthetic */ FirebaseStorageAdapter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReferenceViewHolder(FirebaseStorageAdapter firebaseStorageAdapter, CellSelectionDetailed cell) {
                super(cell);
                Intrinsics.checkNotNullParameter(cell, "cell");
                this.this$0 = firebaseStorageAdapter;
                this.cell = cell;
                cell.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            }

            public final void render(StorageReference item, final Function2<? super Context, ? super String, Unit> callback) {
                Task<Uri> downloadUrl;
                Intrinsics.checkNotNullParameter(callback, "callback");
                if (item != null && (downloadUrl = item.getDownloadUrl()) != null) {
                    final Function1 function1 = new Function1() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter$ReferenceViewHolder$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit render$lambda$1;
                            render$lambda$1 = DevOptsFirebaseStorageListFragment.FirebaseStorageAdapter.ReferenceViewHolder.render$lambda$1(DevOptsFirebaseStorageListFragment.FirebaseStorageAdapter.ReferenceViewHolder.this, callback, (Uri) obj);
                            return render$lambda$1;
                        }
                    };
                    downloadUrl.addOnSuccessListener(new OnSuccessListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter$ReferenceViewHolder$$ExternalSyntheticLambda1
                        @Override // com.google.android.gms.tasks.OnSuccessListener
                        public final void onSuccess(Object obj) {
                            Function1.this.invoke(obj);
                        }
                    });
                }
                this.cell.setText(item != null ? item.getName() : null);
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit render$lambda$1(ReferenceViewHolder referenceViewHolder, final Function2 function2, final Uri uri) {
                referenceViewHolder.cell.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.developeroptions.fragments.DevOptsFirebaseStorageListFragment$FirebaseStorageAdapter$ReferenceViewHolder$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        DevOptsFirebaseStorageListFragment.FirebaseStorageAdapter.ReferenceViewHolder.render$lambda$1$lambda$0(Function2.this, uri, view);
                    }
                });
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void render$lambda$1$lambda$0(Function2 function2, Uri uri, View view) {
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                String uri2 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
                function2.invoke(context, uri2);
            }
        }
    }
}
