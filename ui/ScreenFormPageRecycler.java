package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.UiComponentScreenFormPageRecyclerBinding;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelection;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.moneyfarm.ui.common.FormCellSelectionDetailedWithCTA;
import com.moneyfarm.ui.common.FormCellSelectionEmpty;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailed;
import com.moneyfarm.ui.common.ViewHolderCellSelectionDetailedWithCTA;
import com.moneyfarm.ui.common.ViewHolderCellSelectionEmpty;
import com.moneyfarm.ui.common.ViewHolderHeader;
import com.moneyfarm.ui.common.ViewHolderHeaderSection;
import io.sentry.Session;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ScreenFormPageRecycler.kt */
@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\r\b\u0007\u0018\u00002\u00020\u0001:\u0001)B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0004\u0010\bB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010\u0015\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J!\u0010\u0016\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u0018J;\u0010\u0019\u001a\u00020\u00122\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u0010\u0010 \u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J;\u0010!\u001a\u00020\u00122\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001b\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001c\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u001eJ\u0016\u0010\"\u001a\u00020\u00122\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$J\u000e\u0010&\u001a\u00020\u00122\u0006\u0010'\u001a\u00020%J\u0006\u0010(\u001a\u00020\u0012R\u0010\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/moneyfarm/ui/ScreenFormPageRecycler;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mAdapter", "com/moneyfarm/ui/ScreenFormPageRecycler$mAdapter$1", "Lcom/moneyfarm/ui/ScreenFormPageRecycler$mAdapter$1;", "binding", "Lcom/moneyfarm/databinding/UiComponentScreenFormPageRecyclerBinding;", "setHeaderTitle", "", "txt", "", "setHeaderSubtitle", "setHeaderMarkdown", "textColorRes", "(Ljava/lang/CharSequence;Ljava/lang/Integer;)V", "setHeaderPaddingRes", RRWebVideoEvent.JsonKeys.LEFT, RRWebVideoEvent.JsonKeys.TOP, "right", "bottom", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", "setHeaderSectionTitle", "setHeaderSectionSubtitle", "setHeaderSectionPaddingRes", "setItems", "items", "", "Lcom/moneyfarm/ui/common/FormCellSelection;", "refreshItem", "item", "notifyDataSetChanged", "Adapter", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class ScreenFormPageRecycler extends FrameLayout {
    public static final int $stable = 8;
    private final UiComponentScreenFormPageRecyclerBinding binding;
    private final ScreenFormPageRecycler$mAdapter$1 mAdapter;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1] */
    public ScreenFormPageRecycler(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r7 = new Adapter() { // from class: com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1
        };
        this.mAdapter = r7;
        UiComponentScreenFormPageRecyclerBinding inflate = UiComponentScreenFormPageRecyclerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        inflate.recyclerView.setAdapter((RecyclerView.Adapter) r7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r6v1, types: [com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1] */
    public ScreenFormPageRecycler(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r6 = new Adapter() { // from class: com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1
        };
        this.mAdapter = r6;
        UiComponentScreenFormPageRecyclerBinding inflate = UiComponentScreenFormPageRecyclerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        inflate.recyclerView.setAdapter((RecyclerView.Adapter) r6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1] */
    public ScreenFormPageRecycler(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r5 = new Adapter() { // from class: com.moneyfarm.ui.ScreenFormPageRecycler$mAdapter$1
        };
        this.mAdapter = r5;
        UiComponentScreenFormPageRecyclerBinding inflate = UiComponentScreenFormPageRecyclerBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        inflate.recyclerView.setAdapter((RecyclerView.Adapter) r5);
    }

    public final void setHeaderTitle(CharSequence txt) {
        setMHeaderTitle(txt);
        notifyItemChanged(0);
    }

    public final void setHeaderSubtitle(CharSequence txt) {
        setMHeaderSubtitle(txt);
        notifyItemChanged(0);
    }

    public static /* synthetic */ void setHeaderMarkdown$default(ScreenFormPageRecycler screenFormPageRecycler, CharSequence charSequence, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        screenFormPageRecycler.setHeaderMarkdown(charSequence, num);
    }

    public final void setHeaderMarkdown(CharSequence txt, Integer textColorRes) {
        setMHeaderMarkdown(txt);
        setMHeaderMarkdownColorRes(textColorRes);
        notifyItemChanged(0);
    }

    public static /* synthetic */ void setHeaderPaddingRes$default(ScreenFormPageRecycler screenFormPageRecycler, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        screenFormPageRecycler.setHeaderPaddingRes(num, num2, num3, num4);
    }

    public final void setHeaderPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        setMHeaderPaddingLeft(left);
        setMHeaderPaddingTop(top);
        setMHeaderPaddingRight(right);
        setMHeaderPaddingBottom(bottom);
        notifyItemChanged(0);
    }

    public final void setHeaderSectionTitle(CharSequence txt) {
        setMHeaderSectionTitle(txt);
        notifyItemChanged(1);
    }

    public final void setHeaderSectionSubtitle(CharSequence txt) {
        setMHeaderSectionSubtitle(txt);
        notifyItemChanged(1);
    }

    public static /* synthetic */ void setHeaderSectionPaddingRes$default(ScreenFormPageRecycler screenFormPageRecycler, Integer num, Integer num2, Integer num3, Integer num4, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            num2 = null;
        }
        if ((i & 4) != 0) {
            num3 = null;
        }
        if ((i & 8) != 0) {
            num4 = null;
        }
        screenFormPageRecycler.setHeaderSectionPaddingRes(num, num2, num3, num4);
    }

    public final void setHeaderSectionPaddingRes(Integer left, Integer top, Integer right, Integer bottom) {
        setMHeaderSectionPaddingLeft(left);
        setMHeaderSectionPaddingTop(top);
        setMHeaderSectionPaddingRight(right);
        setMHeaderSectionPaddingBottom(bottom);
        notifyItemChanged(1);
    }

    public final void setItems(List<? extends FormCellSelection> items) {
        getMItems().clear();
        List<FormCellSelection> mItems = getMItems();
        if (items == null) {
            items = CollectionsKt.emptyList();
        }
        mItems.addAll(items);
        notifyDataSetChanged();
    }

    public final void refreshItem(FormCellSelection item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ScreenFormPageRecycler$mAdapter$1 screenFormPageRecycler$mAdapter$1 = this.mAdapter;
        screenFormPageRecycler$mAdapter$1.notifyItemChanged(screenFormPageRecycler$mAdapter$1.getMItems().indexOf(item) + 2);
    }

    public final void notifyDataSetChanged() {
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ScreenFormPageRecycler.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b$\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\"\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010;\u001a\u00020\u0012H\u0016J\u0010\u0010<\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012H\u0002J\u0010\u0010>\u001a\u00020\u00122\u0006\u0010=\u001a\u00020\u0012H\u0016J\u0018\u0010?\u001a\u00020\u00022\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0012H\u0016J\u0018\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020\u00022\u0006\u0010=\u001a\u00020\u0012H\u0016R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\b\"\u0004\b\u0010\u0010\nR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0018\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R\u001e\u0010\u001e\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u001f\u0010\u0014\"\u0004\b \u0010\u0016R\u001e\u0010!\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\"\u0010\u0014\"\u0004\b#\u0010\u0016R\u001c\u0010$\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\b\"\u0004\b&\u0010\nR\u001c\u0010'\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\b\"\u0004\b)\u0010\nR\u001e\u0010*\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R\u001e\u0010-\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b.\u0010\u0014\"\u0004\b/\u0010\u0016R\u001e\u00100\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b1\u0010\u0014\"\u0004\b2\u0010\u0016R\u001e\u00103\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b4\u0010\u0014\"\u0004\b5\u0010\u0016R\u0017\u00106\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:¨\u0006F"}, d2 = {"Lcom/moneyfarm/ui/ScreenFormPageRecycler$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "<init>", "()V", "mHeaderTitle", "", "getMHeaderTitle", "()Ljava/lang/CharSequence;", "setMHeaderTitle", "(Ljava/lang/CharSequence;)V", "mHeaderSubtitle", "getMHeaderSubtitle", "setMHeaderSubtitle", "mHeaderMarkdown", "getMHeaderMarkdown", "setMHeaderMarkdown", "mHeaderMarkdownColorRes", "", "getMHeaderMarkdownColorRes", "()Ljava/lang/Integer;", "setMHeaderMarkdownColorRes", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "mHeaderPaddingLeft", "getMHeaderPaddingLeft", "setMHeaderPaddingLeft", "mHeaderPaddingTop", "getMHeaderPaddingTop", "setMHeaderPaddingTop", "mHeaderPaddingRight", "getMHeaderPaddingRight", "setMHeaderPaddingRight", "mHeaderPaddingBottom", "getMHeaderPaddingBottom", "setMHeaderPaddingBottom", "mHeaderSectionTitle", "getMHeaderSectionTitle", "setMHeaderSectionTitle", "mHeaderSectionSubtitle", "getMHeaderSectionSubtitle", "setMHeaderSectionSubtitle", "mHeaderSectionPaddingLeft", "getMHeaderSectionPaddingLeft", "setMHeaderSectionPaddingLeft", "mHeaderSectionPaddingTop", "getMHeaderSectionPaddingTop", "setMHeaderSectionPaddingTop", "mHeaderSectionPaddingRight", "getMHeaderSectionPaddingRight", "setMHeaderSectionPaddingRight", "mHeaderSectionPaddingBottom", "getMHeaderSectionPaddingBottom", "setMHeaderSectionPaddingBottom", "mItems", "", "Lcom/moneyfarm/ui/common/FormCellSelection;", "getMItems", "()Ljava/util/List;", "getItemCount", "itemPosition", "position", "getItemViewType", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Adapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
        private CharSequence mHeaderMarkdown;
        private Integer mHeaderMarkdownColorRes;
        private Integer mHeaderPaddingBottom;
        private Integer mHeaderPaddingLeft;
        private Integer mHeaderPaddingRight;
        private Integer mHeaderPaddingTop;
        private Integer mHeaderSectionPaddingBottom;
        private Integer mHeaderSectionPaddingLeft;
        private Integer mHeaderSectionPaddingRight;
        private Integer mHeaderSectionPaddingTop;
        private CharSequence mHeaderSectionSubtitle;
        private CharSequence mHeaderSectionTitle;
        private CharSequence mHeaderSubtitle;
        private CharSequence mHeaderTitle;
        private final List<FormCellSelection> mItems = new ArrayList();

        private final int itemPosition(int position) {
            return position - 2;
        }

        public final CharSequence getMHeaderTitle() {
            return this.mHeaderTitle;
        }

        public final void setMHeaderTitle(CharSequence charSequence) {
            this.mHeaderTitle = charSequence;
        }

        public final CharSequence getMHeaderSubtitle() {
            return this.mHeaderSubtitle;
        }

        public final void setMHeaderSubtitle(CharSequence charSequence) {
            this.mHeaderSubtitle = charSequence;
        }

        public final CharSequence getMHeaderMarkdown() {
            return this.mHeaderMarkdown;
        }

        public final void setMHeaderMarkdown(CharSequence charSequence) {
            this.mHeaderMarkdown = charSequence;
        }

        public final Integer getMHeaderMarkdownColorRes() {
            return this.mHeaderMarkdownColorRes;
        }

        public final void setMHeaderMarkdownColorRes(Integer num) {
            this.mHeaderMarkdownColorRes = num;
        }

        public final Integer getMHeaderPaddingLeft() {
            return this.mHeaderPaddingLeft;
        }

        public final void setMHeaderPaddingLeft(Integer num) {
            this.mHeaderPaddingLeft = num;
        }

        public final Integer getMHeaderPaddingTop() {
            return this.mHeaderPaddingTop;
        }

        public final void setMHeaderPaddingTop(Integer num) {
            this.mHeaderPaddingTop = num;
        }

        public final Integer getMHeaderPaddingRight() {
            return this.mHeaderPaddingRight;
        }

        public final void setMHeaderPaddingRight(Integer num) {
            this.mHeaderPaddingRight = num;
        }

        public final Integer getMHeaderPaddingBottom() {
            return this.mHeaderPaddingBottom;
        }

        public final void setMHeaderPaddingBottom(Integer num) {
            this.mHeaderPaddingBottom = num;
        }

        public final CharSequence getMHeaderSectionTitle() {
            return this.mHeaderSectionTitle;
        }

        public final void setMHeaderSectionTitle(CharSequence charSequence) {
            this.mHeaderSectionTitle = charSequence;
        }

        public final CharSequence getMHeaderSectionSubtitle() {
            return this.mHeaderSectionSubtitle;
        }

        public final void setMHeaderSectionSubtitle(CharSequence charSequence) {
            this.mHeaderSectionSubtitle = charSequence;
        }

        public final Integer getMHeaderSectionPaddingLeft() {
            return this.mHeaderSectionPaddingLeft;
        }

        public final void setMHeaderSectionPaddingLeft(Integer num) {
            this.mHeaderSectionPaddingLeft = num;
        }

        public final Integer getMHeaderSectionPaddingTop() {
            return this.mHeaderSectionPaddingTop;
        }

        public final void setMHeaderSectionPaddingTop(Integer num) {
            this.mHeaderSectionPaddingTop = num;
        }

        public final Integer getMHeaderSectionPaddingRight() {
            return this.mHeaderSectionPaddingRight;
        }

        public final void setMHeaderSectionPaddingRight(Integer num) {
            this.mHeaderSectionPaddingRight = num;
        }

        public final Integer getMHeaderSectionPaddingBottom() {
            return this.mHeaderSectionPaddingBottom;
        }

        public final void setMHeaderSectionPaddingBottom(Integer num) {
            this.mHeaderSectionPaddingBottom = num;
        }

        public final List<FormCellSelection> getMItems() {
            return this.mItems;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getGlobalSize() {
            return this.mItems.size() + 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int position) {
            if (position == 0) {
                return 100;
            }
            if (position != 1) {
                return this.mItems.get(itemPosition(position)).mo20870getType().ordinal();
            }
            return 101;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            if (viewType == CellSelectionType.Empty.ordinal()) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new ViewHolderCellSelectionEmpty(new CellSelection(context));
            }
            if (viewType == CellSelectionType.Detailed.ordinal()) {
                Context context2 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                return new ViewHolderCellSelectionDetailed(new CellSelectionDetailed(context2));
            }
            if (viewType == CellSelectionType.DetailedWithCTA.ordinal()) {
                return new ViewHolderCellSelectionDetailedWithCTA(parent);
            }
            if (viewType == 101) {
                Context context3 = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                return new ViewHolderHeaderSection(new HeaderSection(context3));
            }
            Context context4 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            return new ViewHolderHeader(new HeaderSimpleMarkdown(context4, null, 0, 6, null));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            if (holder instanceof ViewHolderCellSelectionEmpty) {
                FormCellSelection formCellSelection = this.mItems.get(itemPosition(position));
                Intrinsics.checkNotNull(formCellSelection, "null cannot be cast to non-null type com.moneyfarm.ui.common.FormCellSelectionEmpty");
                ((ViewHolderCellSelectionEmpty) holder).setItem((FormCellSelectionEmpty) formCellSelection);
                return;
            }
            if (holder instanceof ViewHolderCellSelectionDetailed) {
                FormCellSelection formCellSelection2 = this.mItems.get(itemPosition(position));
                Intrinsics.checkNotNull(formCellSelection2, "null cannot be cast to non-null type com.moneyfarm.ui.common.FormCellSelectionDetailed");
                ((ViewHolderCellSelectionDetailed) holder).setItem((FormCellSelectionDetailed) formCellSelection2);
                return;
            }
            if (holder instanceof ViewHolderCellSelectionDetailedWithCTA) {
                FormCellSelection formCellSelection3 = this.mItems.get(itemPosition(position));
                Intrinsics.checkNotNull(formCellSelection3, "null cannot be cast to non-null type com.moneyfarm.ui.common.FormCellSelectionDetailedWithCTA");
                ((ViewHolderCellSelectionDetailedWithCTA) holder).setItem((FormCellSelectionDetailedWithCTA) formCellSelection3);
            } else if (holder instanceof ViewHolderHeaderSection) {
                ViewHolderHeaderSection viewHolderHeaderSection = (ViewHolderHeaderSection) holder;
                viewHolderHeaderSection.setPaddingRes(this.mHeaderSectionPaddingLeft, this.mHeaderSectionPaddingTop, this.mHeaderSectionPaddingRight, this.mHeaderSectionPaddingBottom);
                ViewHolderHeaderSection.setItem$default(viewHolderHeaderSection, this.mHeaderSectionTitle, this.mHeaderSectionSubtitle, false, 4, null);
            } else if (holder instanceof ViewHolderHeader) {
                ViewHolderHeader viewHolderHeader = (ViewHolderHeader) holder;
                viewHolderHeader.setPaddingRes(this.mHeaderPaddingLeft, this.mHeaderPaddingTop, this.mHeaderPaddingRight, this.mHeaderPaddingBottom);
                viewHolderHeader.setItem(this.mHeaderTitle, this.mHeaderSubtitle, this.mHeaderMarkdown, this.mHeaderMarkdownColorRes);
            }
        }
    }
}
