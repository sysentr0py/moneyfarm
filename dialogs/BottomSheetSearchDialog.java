package com.moneyfarm.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.compose.material.MenuKt;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.compose.DialogNavigator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.dialogs.BottomSheetSearchDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.InputBaseField;
import com.moneyfarm.ui.InputTextField;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedCardSlice;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: BottomSheetSearchDialog.kt */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u000256B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0019\u001a\u00020\u00102\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u0014J\n\u0010\u001d\u001a\u0004\u0018\u00010\tH\u0014J\u0018\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0010H\u0016J\u0014\u0010\"\u001a\u00020\u00182\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$J\b\u0010&\u001a\u00020\u0018H\u0016J\u000e\u0010'\u001a\u00020\u00182\u0006\u0010(\u001a\u00020)Ji\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\b\u0010!\u001a\u0004\u0018\u00010\u00102\b\u0010-\u001a\u0004\u0018\u00010\u00072\b\u0010.\u001a\u0004\u0018\u00010\u00072\f\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010/\u001a\u0002002%\b\u0002\u00101\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014J\u001c\u00102\u001a\u00020\u00002\u0014\u0010/\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014J\u0010\u00104\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010\u0010R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0013\u001a\u001f\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetSearchDialog;", "Lcom/moneyfarm/dialogs/AbsBottomSheetFullScreenDialogFragment;", "<init>", "()V", "mAdapter", "Lcom/moneyfarm/dialogs/BottomSheetSearchDialog$Adapter;", "mSearchPreFilledText", "", "mCustomViewContainer", "Landroid/view/ViewGroup;", "mHintText", "mSearch", "Lcom/moneyfarm/ui/InputTextField;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mWait", "Landroid/view/View;", "mProgress", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "mOnHandleKeywordAsync", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "inputTextField", "", "onInflateView", "context", "Landroid/content/Context;", "parent", "getCustomViewContainer", "onCreateBottomSheet", DialogNavigator.NAME, "Landroid/app/Dialog;", "view", "onItemsChanged", "items", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "onStart", "setLoading", "loading", "", "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "searchPreFilledText", "hintText", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/moneyfarm/dialogs/BottomSheetSearchDialog$OnItemSelectedListener;", "onHandleKeywordAsync", "setOnDismissListener", "Lcom/google/android/material/bottomsheet/BottomSheetDialogFragment;", "setCustomView", "OnItemSelectedListener", "Adapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class BottomSheetSearchDialog extends AbsBottomSheetFullScreenDialogFragment {
    public static final int $stable = 8;
    private Adapter mAdapter;
    private ViewGroup mCustomViewContainer;
    private CharSequence mHintText;
    private Function1<? super InputTextField, Unit> mOnHandleKeywordAsync;
    private SwipeRefreshLayout mProgress;
    private RecyclerView mRecyclerView;
    private InputTextField mSearch;
    private CharSequence mSearchPreFilledText;
    private View mWait;

    /* compiled from: BottomSheetSearchDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetSearchDialog$OnItemSelectedListener;", "", "onItemClick", "", DialogNavigator.NAME, "Lcom/moneyfarm/dialogs/BottomSheetSearchDialog;", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface OnItemSelectedListener {
        void onItemClick(BottomSheetSearchDialog r1, FormCellSelectionDetailed item);
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    protected View onInflateView(Context context, ViewGroup parent) {
        View inflate = View.inflate(context, R.layout.ui_component_bottom_sheet_search_dialog, null);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    /* renamed from: getCustomViewContainer, reason: from getter */
    protected ViewGroup getMCustomViewContainer() {
        return this.mCustomViewContainer;
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment
    public void onCreateBottomSheet(Dialog r5, View view) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(r5, "dialog");
        Intrinsics.checkNotNullParameter(view, "view");
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.root);
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.height = Resources.getSystem().getDisplayMetrics().heightPixels;
        linearLayout.setLayoutParams(layoutParams2);
        this.mCustomViewContainer = (ViewGroup) view.findViewById(R.id.customViewContainer);
        this.mRecyclerView = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.mWait = view.findViewById(R.id.wait);
        this.mProgress = (SwipeRefreshLayout) view.findViewById(R.id.progressLayer);
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        }
        Adapter adapter = this.mAdapter;
        if (adapter != null && (recyclerView = this.mRecyclerView) != null) {
            recyclerView.setAdapter(adapter);
        }
        final InputTextField inputTextField = (InputTextField) view.findViewById(R.id.searchField);
        if (inputTextField != null) {
            this.mSearch = inputTextField;
            inputTextField.setBackgroundResources(Integer.valueOf(R.drawable.simple_input_error), Integer.valueOf(R.drawable.simple_input), Integer.valueOf(R.drawable.simple_input_focused));
            inputTextField.setText(this.mSearchPreFilledText);
            inputTextField.setHintText(this.mHintText);
            inputTextField.setIcon(HugeIcons.INSTANCE.getIcon("search-01"));
            inputTextField.enableClearInput(true);
            inputTextField.setAfterTextChanged(new Function1() { // from class: com.moneyfarm.dialogs.BottomSheetSearchDialog$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit onCreateBottomSheet$lambda$2$lambda$1;
                    onCreateBottomSheet$lambda$2$lambda$1 = BottomSheetSearchDialog.onCreateBottomSheet$lambda$2$lambda$1(BottomSheetSearchDialog.this, inputTextField, (Editable) obj);
                    return onCreateBottomSheet$lambda$2$lambda$1;
                }
            });
            inputTextField.setText(null);
        }
    }

    public static final Unit onCreateBottomSheet$lambda$2$lambda$1(BottomSheetSearchDialog bottomSheetSearchDialog, InputTextField inputTextField, Editable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Function1<? super InputTextField, Unit> function1 = bottomSheetSearchDialog.mOnHandleKeywordAsync;
        if (function1 != null) {
            function1.invoke(inputTextField);
        } else {
            Adapter adapter = bottomSheetSearchDialog.mAdapter;
            if (adapter != null) {
                adapter.filterItems(it.toString());
            }
        }
        return Unit.INSTANCE;
    }

    public final void onItemsChanged(List<? extends FormCellSelectionDetailed> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.setItems(items);
        }
    }

    @Override // com.moneyfarm.dialogs.AbsBottomSheetFullScreenDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        InputTextField inputTextField = this.mSearch;
        if (inputTextField != null) {
            inputTextField.setText(this.mSearchPreFilledText);
        }
        InputTextField inputTextField2 = this.mSearch;
        if (inputTextField2 != null) {
            InputBaseField.showKeyboard$default(inputTextField2, null, 1, null);
        }
    }

    public final void setLoading(boolean loading) {
        if (this.mWait == null || this.mProgress == null) {
            return;
        }
        if (loading) {
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.post(new Runnable() { // from class: com.moneyfarm.dialogs.BottomSheetSearchDialog$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        BottomSheetSearchDialog.setLoading$lambda$3(BottomSheetSearchDialog.this);
                    }
                });
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.mRecyclerView;
        if (recyclerView2 != null) {
            recyclerView2.post(new Runnable() { // from class: com.moneyfarm.dialogs.BottomSheetSearchDialog$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    BottomSheetSearchDialog.setLoading$lambda$4(BottomSheetSearchDialog.this);
                }
            });
        }
    }

    public static final void setLoading$lambda$3(BottomSheetSearchDialog bottomSheetSearchDialog) {
        SwipeRefreshLayout swipeRefreshLayout = bottomSheetSearchDialog.mProgress;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(true);
        }
        View view = bottomSheetSearchDialog.mWait;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static final void setLoading$lambda$4(BottomSheetSearchDialog bottomSheetSearchDialog) {
        SwipeRefreshLayout swipeRefreshLayout = bottomSheetSearchDialog.mProgress;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setRefreshing(false);
        }
        View view = bottomSheetSearchDialog.mWait;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final BottomSheetSearchDialog show(FragmentManager fragmentManager, View view, CharSequence searchPreFilledText, CharSequence hintText, List<? extends FormCellSelectionDetailed> items, final OnItemSelectedListener r7, Function1<? super InputTextField, Unit> onHandleKeywordAsync) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(r7, "listener");
        CommonUtils.INSTANCE.closeKeyboard(view);
        this.mSearchPreFilledText = searchPreFilledText;
        this.mHintText = hintText;
        this.mOnHandleKeywordAsync = onHandleKeywordAsync;
        this.mAdapter = new Adapter() { // from class: com.moneyfarm.dialogs.BottomSheetSearchDialog$show$1
            @Override // com.moneyfarm.dialogs.BottomSheetSearchDialog.Adapter
            public void onItemClick(FormCellSelectionDetailed item) {
                InputTextField inputTextField;
                Intrinsics.checkNotNullParameter(item, "item");
                CommonUtils.Companion companion = CommonUtils.INSTANCE;
                inputTextField = BottomSheetSearchDialog.this.mSearch;
                companion.closeKeyboard(inputTextField);
                r7.onItemClick(BottomSheetSearchDialog.this, item);
            }
        }.setItems(items);
        show(fragmentManager, "BottomSheetSearchDialog");
        return this;
    }

    public final BottomSheetSearchDialog setOnDismissListener(Function1<? super BottomSheetDialogFragment, Unit> r1) {
        super.setOnDismissListenerInternal(r1);
        return this;
    }

    public final BottomSheetSearchDialog setCustomView(View view) {
        super.setCustomViewInternal(view);
        return this;
    }

    /* compiled from: BottomSheetSearchDialog.kt */
    @Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\"\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0016\u0010\u0011\u001a\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0013J\u000e\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\fH\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0018\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\fH\u0016J\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\fH\u0016R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetSearchDialog$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onItemClick", "", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "hasPrev", "", "position", "", "hasNext", "mItems", "", "mFilteredItems", "setItems", "items", "", "filterItems", "keyword", "", "getItemCount", "getItemViewType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private final List<FormCellSelectionDetailed> mItems = new ArrayList();
        private final List<FormCellSelectionDetailed> mFilteredItems = new ArrayList();

        public abstract void onItemClick(FormCellSelectionDetailed item);

        private final boolean hasPrev(int position) {
            return CollectionsKt.getOrNull(this.mItems, position - 1) != null;
        }

        private final boolean hasNext(int position) {
            return CollectionsKt.getOrNull(this.mItems, position + 1) != null;
        }

        public final Adapter setItems(List<? extends FormCellSelectionDetailed> items) {
            this.mItems.clear();
            List<FormCellSelectionDetailed> list = this.mItems;
            if (items == null) {
                items = CollectionsKt.emptyList();
            }
            list.addAll(items);
            this.mFilteredItems.clear();
            this.mFilteredItems.addAll(this.mItems);
            notifyDataSetChanged();
            return this;
        }

        public final void filterItems(String keyword) {
            ArrayList arrayList;
            CharSequence charSequence;
            Intrinsics.checkNotNullParameter(keyword, "keyword");
            this.mFilteredItems.clear();
            List<FormCellSelectionDetailed> list = this.mFilteredItems;
            String str = keyword;
            if (str.length() == 0) {
                arrayList = this.mItems;
            } else {
                List<FormCellSelectionDetailed> list2 = this.mItems;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list2) {
                    CharSequence[] searchIn = ((FormCellSelectionDetailed) obj).searchIn();
                    int length = searchIn.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            charSequence = null;
                            break;
                        }
                        charSequence = searchIn[i];
                        if (charSequence != null && StringsKt.contains(charSequence, (CharSequence) str, true)) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    if (charSequence != null) {
                        arrayList2.add(obj);
                    }
                }
                arrayList = arrayList2;
            }
            list.addAll(arrayList);
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.mFilteredItems.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.mFilteredItems.get(position).mo20870getType().ordinal();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            return new ViewHolderCellSelectionDetailedCardSlice(new CellSelectionDetailed(context));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            String str;
            String obj;
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewHolderCellSelectionDetailedCardSlice) {
                final FormCellSelectionDetailed formCellSelectionDetailed = this.mFilteredItems.get(position);
                ViewHolderCellSelectionDetailedCardSlice viewHolderCellSelectionDetailedCardSlice = (ViewHolderCellSelectionDetailedCardSlice) holder;
                CharSequence charSequence = formCellSelectionDetailed.get$text();
                String str2 = "";
                if (charSequence == null || (str = charSequence.toString()) == null) {
                    str = "";
                }
                String str3 = str;
                CharSequence footer = formCellSelectionDetailed.getFooter();
                if (footer != null && (obj = footer.toString()) != null) {
                    str2 = obj;
                }
                ViewHolderCellSelectionDetailedCardSlice.setItem$default(viewHolderCellSelectionDetailedCardSlice, new ViewHolderCellSelectionDetailedCardSlice.Entry(str3, str2, formCellSelectionDetailed.get$icon(), null, false, null, null, new View.OnClickListener() { // from class: com.moneyfarm.dialogs.BottomSheetSearchDialog$Adapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BottomSheetSearchDialog.Adapter.onBindViewHolder$lambda$3$lambda$2(FormCellSelectionDetailed.this, this, view);
                    }
                }, MenuKt.InTransitionDuration, null), !hasPrev(position), !hasNext(position), false, formCellSelectionDetailed.get$enabled(), false, false, 96, null);
            }
        }

        public static final void onBindViewHolder$lambda$3$lambda$2(FormCellSelectionDetailed formCellSelectionDetailed, Adapter adapter, View view) {
            Function0<Unit> onClick = formCellSelectionDetailed.onClick();
            if (onClick != null) {
                onClick.invoke();
            }
            adapter.onItemClick(formCellSelectionDetailed);
        }
    }
}
