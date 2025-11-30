package com.moneyfarm.dialogs;

import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.compose.DialogNavigator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.UiComponentBottomSheetDialogBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.components.MfBottomSheetFragment;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.CellSelectionDetailed;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailed;
import defpackage.TYPE_HEADER;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BottomSheetDialog.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0003@ABB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010 \u001a\u00020\u001d2\b\u0010!\u001a\u0004\u0018\u00010\u0012J\\\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010+\u001a\u00020,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010.\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000bJ\\\u0010\"\u001a\u00020\u00002\u0006\u00100\u001a\u0002012\f\u0010%\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010(\u001a\u00020)2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010+\u001a\u00020,2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010.\u001a\u00020\t2\n\b\u0002\u0010/\u001a\u0004\u0018\u00010\u000bJ\u000e\u00102\u001a\u00020\u00002\u0006\u00100\u001a\u000201J\u000e\u00102\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$J\b\u00103\u001a\u00020\u001dH\u0002J\u001f\u00104\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u00152\n\b\u0003\u00106\u001a\u0004\u0018\u00010\u000f¢\u0006\u0002\u00107J\u0006\u00108\u001a\u00020\u001dJ>\u00109\u001a\u00020\u001d26\u0010:\u001a2\u0012\u0013\u0012\u00110'¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(>\u0012\u0013\u0012\u00110?¢\u0006\f\b<\u0012\b\b=\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001d0;R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006C"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetDialog;", "Lcom/moneyfarm/ds/components/MfBottomSheetFragment;", "<init>", "()V", "mAdapter", "Lcom/moneyfarm/dialogs/BottomSheetDialog$Adapter;", "mActionButtonLabel", "", "mActionButtonStyle", "Lcom/moneyfarm/ui/ButtonSimple$Style;", "mActionButtonListener", "Landroid/view/View$OnClickListener;", "mRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "mCustomViewBottomPaddingRes", "", "Ljava/lang/Integer;", "mOnDismissListener", "Lcom/moneyfarm/dialogs/BottomSheetDialog$OnDismissListener;", "mBottomSheetTitle", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDismiss", "", DialogNavigator.NAME, "Landroid/content/DialogInterface;", "setOnDismissListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "show", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "items", "", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "onItemsSelectedListener", "Lcom/moneyfarm/dialogs/BottomSheetDialog$OnItemSelectedListener;", "title", "dismissOnItemClick", "", "actionButtonLabel", "actionButtonStyle", "actionButtonListener", Request.JsonKeys.FRAGMENT, "Landroidx/fragment/app/Fragment;", "showEmpty", "setCustomViewPadding", "setCustomView", "view", "bottomPaddingRes", "(Landroid/view/View;Ljava/lang/Integer;)Lcom/moneyfarm/dialogs/BottomSheetDialog;", "notifyDataSetChanged", "setTextViewHTMLHandler", "handler", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "item", "Landroid/widget/TextView;", "OnItemSelectedListener", "OnDismissListener", "Adapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public class BottomSheetDialog extends MfBottomSheetFragment {
    public static final int $stable = 8;
    private String mActionButtonLabel;
    private View.OnClickListener mActionButtonListener;
    private ButtonSimple.Style mActionButtonStyle = ButtonSimple.Style.Primary.INSTANCE;
    private Adapter mAdapter;
    private String mBottomSheetTitle;
    private Integer mCustomViewBottomPaddingRes;
    private OnDismissListener mOnDismissListener;
    private RecyclerView mRecyclerView;

    /* compiled from: BottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetDialog$OnDismissListener;", "", "onDismiss", "", DialogNavigator.NAME, "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface OnDismissListener {
        void onDismiss(BottomSheetDialog r1);
    }

    /* compiled from: BottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetDialog$OnItemSelectedListener;", "", "onItemClick", "", DialogNavigator.NAME, "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public interface OnItemSelectedListener {
        void onItemClick(BottomSheetDialog r1, FormCellSelectionDetailed item);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup r6, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        UiComponentBottomSheetDialogBinding inflate = UiComponentBottomSheetDialogBinding.inflate(inflater, r6, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.mRecyclerView = inflate.recyclerView;
        inflate.recyclerView.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            inflate.recyclerView.setAdapter(adapter);
        }
        String str = this.mActionButtonLabel;
        if (str != null) {
            ButtonSimple.setText$default(inflate.actionButton, str, false, 2, null);
            inflate.actionButton.setStyle(this.mActionButtonStyle);
            ButtonSimple buttonSimple = inflate.actionButton;
            View.OnClickListener onClickListener = this.mActionButtonListener;
            if (onClickListener == null) {
                onClickListener = new View.OnClickListener() { // from class: com.moneyfarm.dialogs.BottomSheetDialog$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BottomSheetDialog.this.dismiss();
                    }
                };
            }
            buttonSimple.setOnClickListener(onClickListener);
            inflate.actionButton.setVisibility(0);
        }
        if (this.mCustomViewBottomPaddingRes != null) {
            setCustomViewPadding();
        } else if (inflate.actionButton.getVisibility() == 0) {
            RecyclerView recyclerView = inflate.recyclerView;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), 0);
        }
        TextView bottomSheetTitle = inflate.bottomSheetTitle;
        Intrinsics.checkNotNullExpressionValue(bottomSheetTitle, "bottomSheetTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(bottomSheetTitle, this.mBottomSheetTitle);
        return root;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r2, "dialog");
        super.onDismiss(r2);
        OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(this);
        }
    }

    public final void setOnDismissListener(OnDismissListener r1) {
        this.mOnDismissListener = r1;
    }

    public static /* synthetic */ BottomSheetDialog show$default(BottomSheetDialog bottomSheetDialog, FragmentManager fragmentManager, List list, OnItemSelectedListener onItemSelectedListener, String str, boolean z, String str2, ButtonSimple.Style style, View.OnClickListener onClickListener, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            style = ButtonSimple.Style.Primary.INSTANCE;
        }
        if ((i & 128) != 0) {
            onClickListener = null;
        }
        return bottomSheetDialog.show(fragmentManager, (List<? extends FormCellSelectionDetailed>) list, onItemSelectedListener, str, z, str2, style, onClickListener);
    }

    public final BottomSheetDialog show(FragmentManager fragmentManager, List<? extends FormCellSelectionDetailed> items, final OnItemSelectedListener onItemsSelectedListener, String title, final boolean dismissOnItemClick, String actionButtonLabel, ButtonSimple.Style actionButtonStyle, View.OnClickListener actionButtonListener) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemsSelectedListener, "onItemsSelectedListener");
        Intrinsics.checkNotNullParameter(actionButtonStyle, "actionButtonStyle");
        this.mBottomSheetTitle = title;
        this.mActionButtonLabel = actionButtonLabel;
        this.mActionButtonStyle = actionButtonStyle;
        this.mActionButtonListener = actionButtonListener;
        this.mAdapter = new Adapter() { // from class: com.moneyfarm.dialogs.BottomSheetDialog$show$1
            @Override // com.moneyfarm.dialogs.BottomSheetDialog.Adapter
            public void onItemClick(FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(item, "item");
                BottomSheetDialog.OnItemSelectedListener.this.onItemClick(this, item);
                if (dismissOnItemClick) {
                    this.dismiss();
                }
            }
        }.setItems(items);
        show(fragmentManager, "BottomSheetDialog");
        return this;
    }

    public static /* synthetic */ BottomSheetDialog show$default(BottomSheetDialog bottomSheetDialog, Fragment fragment, List list, OnItemSelectedListener onItemSelectedListener, String str, boolean z, String str2, ButtonSimple.Style style, View.OnClickListener onClickListener, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: show");
        }
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        if ((i & 32) != 0) {
            str2 = null;
        }
        if ((i & 64) != 0) {
            style = ButtonSimple.Style.Primary.INSTANCE;
        }
        if ((i & 128) != 0) {
            onClickListener = null;
        }
        return bottomSheetDialog.show(fragment, (List<? extends FormCellSelectionDetailed>) list, onItemSelectedListener, str, z, str2, style, onClickListener);
    }

    public final BottomSheetDialog show(Fragment r11, List<? extends FormCellSelectionDetailed> items, OnItemSelectedListener onItemsSelectedListener, String title, boolean dismissOnItemClick, String actionButtonLabel, ButtonSimple.Style actionButtonStyle, View.OnClickListener actionButtonListener) {
        Intrinsics.checkNotNullParameter(r11, "fragment");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(onItemsSelectedListener, "onItemsSelectedListener");
        Intrinsics.checkNotNullParameter(actionButtonStyle, "actionButtonStyle");
        CommonUtils.INSTANCE.closeKeyboard(r11.getView());
        FragmentManager childFragmentManager = r11.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        show(childFragmentManager, items, onItemsSelectedListener, title, dismissOnItemClick, actionButtonLabel, actionButtonStyle, actionButtonListener);
        return this;
    }

    public final BottomSheetDialog showEmpty(Fragment r3) {
        Intrinsics.checkNotNullParameter(r3, "fragment");
        CommonUtils.INSTANCE.closeKeyboard(r3.getView());
        FragmentManager childFragmentManager = r3.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        showEmpty(childFragmentManager);
        return this;
    }

    public final BottomSheetDialog showEmpty(FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        this.mAdapter = new Adapter() { // from class: com.moneyfarm.dialogs.BottomSheetDialog$showEmpty$1
            @Override // com.moneyfarm.dialogs.BottomSheetDialog.Adapter
            public void onItemClick(FormCellSelectionDetailed item) {
                Intrinsics.checkNotNullParameter(item, "item");
            }
        };
        show(fragmentManager, "BottomSheetDialog");
        return this;
    }

    private final void setCustomViewPadding() {
        Integer num = this.mCustomViewBottomPaddingRes;
        if (num != null) {
            int intValue = num.intValue();
            RecyclerView recyclerView = this.mRecyclerView;
            if (recyclerView != null) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), recyclerView.getResources().getDimensionPixelSize(intValue));
            }
        }
    }

    public static /* synthetic */ BottomSheetDialog setCustomView$default(BottomSheetDialog bottomSheetDialog, View view, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setCustomView");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return bottomSheetDialog.setCustomView(view, num);
    }

    public final BottomSheetDialog setCustomView(View view, Integer bottomPaddingRes) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.mCustomViewBottomPaddingRes = bottomPaddingRes;
        setCustomViewPadding();
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.setCustomView(view);
        }
        return this;
    }

    public final void notifyDataSetChanged() {
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    public final void setTextViewHTMLHandler(Function2<? super FormCellSelectionDetailed, ? super TextView, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Adapter adapter = this.mAdapter;
        if (adapter != null) {
            adapter.setMTextViewHTMLHandler(handler);
        }
        Adapter adapter2 = this.mAdapter;
        if (adapter2 != null) {
            adapter2.notifyDataSetChanged();
        }
    }

    /* compiled from: BottomSheetDialog.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\"\u0018\u0000 -2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002-.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0014\u0010\u001f\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\b0!J\u000e\u0010\"\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0010J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016J\u0018\u0010'\u001a\u00020\u00022\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020$H\u0016J\u0018\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00022\u0006\u0010&\u001a\u00020$H\u0016R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014RL\u0010\u0015\u001a4\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006/"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetDialog$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "onItemClick", "", "item", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "mItems", "", "getMItems", "()Ljava/util/List;", "setMItems", "(Ljava/util/List;)V", "mCustomView", "Landroid/view/View;", "getMCustomView", "()Landroid/view/View;", "setMCustomView", "(Landroid/view/View;)V", "mTextViewHTMLHandler", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "Landroid/widget/TextView;", "view", "getMTextViewHTMLHandler", "()Lkotlin/jvm/functions/Function2;", "setMTextViewHTMLHandler", "(Lkotlin/jvm/functions/Function2;)V", "setItems", "items", "", "setCustomView", "getItemCount", "", "getItemViewType", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "holder", "Companion", "ViewHolderCustom", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static abstract class Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private static final int CUSTOM = 1;
        private static final int DEFAULT = 0;
        private View mCustomView;
        private List<FormCellSelectionDetailed> mItems = new ArrayList();
        private Function2<? super FormCellSelectionDetailed, ? super TextView, Unit> mTextViewHTMLHandler;

        public abstract void onItemClick(FormCellSelectionDetailed item);

        /* compiled from: BottomSheetDialog.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/dialogs/BottomSheetDialog$Adapter$ViewHolderCustom;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "view", "Landroid/view/View;", "<init>", "(Landroid/view/View;)V", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes9.dex */
        public static final class ViewHolderCustom extends RecyclerView.ViewHolder {
            public static final int $stable = 8;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolderCustom(View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                TYPE_HEADER.setRecyclerViewLayoutParams(view);
            }
        }

        public final List<FormCellSelectionDetailed> getMItems() {
            return this.mItems;
        }

        public final void setMItems(List<FormCellSelectionDetailed> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.mItems = list;
        }

        public final View getMCustomView() {
            return this.mCustomView;
        }

        public final void setMCustomView(View view) {
            this.mCustomView = view;
        }

        public final Function2<FormCellSelectionDetailed, TextView, Unit> getMTextViewHTMLHandler() {
            return this.mTextViewHTMLHandler;
        }

        public final void setMTextViewHTMLHandler(Function2<? super FormCellSelectionDetailed, ? super TextView, Unit> function2) {
            this.mTextViewHTMLHandler = function2;
        }

        public final Adapter setItems(List<? extends FormCellSelectionDetailed> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.mItems.clear();
            this.mItems.addAll(items);
            notifyDataSetChanged();
            return this;
        }

        public final Adapter setCustomView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.mItems.clear();
            this.mCustomView = view;
            notifyDataSetChanged();
            return this;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            if (this.mCustomView != null) {
                return 1;
            }
            return this.mItems.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            return this.mCustomView != null ? 1 : 0;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = this.mCustomView;
            if (viewType == 1 && view != null) {
                return new ViewHolderCustom(view);
            }
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            CellSelectionDetailed cellSelectionDetailed = new CellSelectionDetailed(context);
            cellSelectionDetailed.getHeaderView().setTextSize(0, parent.getResources().getDimension(R.dimen.Typography_H5));
            cellSelectionDetailed.getTextView().setTextSize(0, parent.getResources().getDimension(R.dimen.Typography_Body2));
            cellSelectionDetailed.findViewById(com.moneyfarm.R.id.dividerHeaderText).getLayoutParams().height = parent.getResources().getDimensionPixelSize(com.moneyfarm.R.dimen.CommonMargin2);
            return new ViewHolderCellSelectionDetailed(cellSelectionDetailed);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewHolderCellSelectionDetailed) {
                final FormCellSelectionDetailed formCellSelectionDetailed = this.mItems.get(position);
                ViewHolderCellSelectionDetailed viewHolderCellSelectionDetailed = (ViewHolderCellSelectionDetailed) holder;
                viewHolderCellSelectionDetailed.setItem(formCellSelectionDetailed);
                holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.dialogs.BottomSheetDialog$Adapter$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BottomSheetDialog.Adapter.this.onItemClick(formCellSelectionDetailed);
                    }
                });
                Function2<? super FormCellSelectionDetailed, ? super TextView, Unit> function2 = this.mTextViewHTMLHandler;
                if (function2 != null) {
                    function2.invoke(formCellSelectionDetailed, viewHolderCellSelectionDetailed.getMContent().getTextView());
                }
            }
        }
    }
}
