package com.moneyfarm.ui.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.AsyncListDiffer;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.moneyfarm.databinding.PageHeaderViewHolderBinding;
import com.moneyfarm.ui.PageView;
import com.moneyfarm.ui.adapter.PageHeaderAdapter;
import io.sentry.protocol.Device;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PageHeaderAdapter.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001b2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0013H\u0016R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\n\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ui/adapter/PageHeaderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$ViewHolder;", "<init>", "()V", "differ", "Landroidx/recyclerview/widget/AsyncListDiffer;", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "kotlin.jvm.PlatformType", "value", Device.JsonKeys.MODEL, "getModel", "()Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "setModel", "(Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;)V", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "getItemCount", "onBindViewHolder", "", "holder", "position", "ViewHolder", ExifInterface.TAG_MODEL, "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PageHeaderAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final AsyncListDiffer<Model> differ = new AsyncListDiffer<>(this, DIFF_CALLBACK);
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;
    private static final DiffUtil.ItemCallback<Model> DIFF_CALLBACK = new DiffUtil.ItemCallback<Model>() { // from class: com.moneyfarm.ui.adapter.PageHeaderAdapter$Companion$DIFF_CALLBACK$1
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areItemsTheSame(PageHeaderAdapter.Model oldItem, PageHeaderAdapter.Model newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public boolean areContentsTheSame(PageHeaderAdapter.Model oldItem, PageHeaderAdapter.Model newItem) {
            Intrinsics.checkNotNullParameter(oldItem, "oldItem");
            Intrinsics.checkNotNullParameter(newItem, "newItem");
            return Intrinsics.areEqual(oldItem, newItem);
        }
    };

    public final Model getModel() {
        List<Model> currentList = this.differ.getCurrentList();
        Intrinsics.checkNotNullExpressionValue(currentList, "getCurrentList(...)");
        return (Model) CollectionsKt.firstOrNull((List) currentList);
    }

    public final void setModel(Model model) {
        this.differ.submitList(model != null ? CollectionsKt.listOf(model) : null);
    }

    /* compiled from: PageHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/moneyfarm/databinding/PageHeaderViewHolderBinding;", "<init>", "(Lcom/moneyfarm/databinding/PageHeaderViewHolderBinding;)V", "bind", "", Device.JsonKeys.MODEL, "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;
        private final PageHeaderViewHolderBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(PageHeaderViewHolderBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final void bind(Model model) {
            Intrinsics.checkNotNullParameter(model, "model");
            PageView pageView = this.binding.pageHeader;
            pageView.setTitle(model.getTitle());
            pageView.setMarkdown(model.getMarkdown());
            pageView.setCaption(model.getCaption());
            pageView.setCaptionSideImage(model.getCaptionSideImage());
            pageView.setIllustration(model.getIllustration());
            pageView.setStyle(model.getStyle());
            this.binding.getRoot().setShowDividers(model.getShowDivider() ? 4 : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PageHeaderViewHolderBinding inflate = PageHeaderViewHolderBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: getItemCount */
    public int getGlobalSize() {
        return this.differ.getCurrentList().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Model model = getModel();
        if (model != null) {
            holder.bind(model);
        }
    }

    /* compiled from: PageHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JS\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "", "title", "", "markdown", "caption", "captionSideImage", "", "illustration", "showDivider", "", "style", "Lcom/moneyfarm/ui/PageView$Style;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIZLcom/moneyfarm/ui/PageView$Style;)V", "getTitle", "()Ljava/lang/String;", "getMarkdown", "getCaption", "getCaptionSideImage", "()I", "getIllustration", "getShowDivider", "()Z", "getStyle", "()Lcom/moneyfarm/ui/PageView$Style;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class Model {
        public static final int $stable = 0;
        private final String caption;
        private final int captionSideImage;
        private final int illustration;
        private final String markdown;
        private final boolean showDivider;
        private final PageView.Style style;
        private final String title;

        public static /* synthetic */ Model copy$default(Model model, String str, String str2, String str3, int i, int i2, boolean z, PageView.Style style, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                str = model.title;
            }
            if ((i3 & 2) != 0) {
                str2 = model.markdown;
            }
            if ((i3 & 4) != 0) {
                str3 = model.caption;
            }
            if ((i3 & 8) != 0) {
                i = model.captionSideImage;
            }
            if ((i3 & 16) != 0) {
                i2 = model.illustration;
            }
            if ((i3 & 32) != 0) {
                z = model.showDivider;
            }
            if ((i3 & 64) != 0) {
                style = model.style;
            }
            boolean z2 = z;
            PageView.Style style2 = style;
            int i4 = i2;
            String str4 = str3;
            return model.copy(str, str2, str4, i, i4, z2, style2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component2, reason: from getter */
        public final String getMarkdown() {
            return this.markdown;
        }

        /* renamed from: component3, reason: from getter */
        public final String getCaption() {
            return this.caption;
        }

        /* renamed from: component4, reason: from getter */
        public final int getCaptionSideImage() {
            return this.captionSideImage;
        }

        /* renamed from: component5, reason: from getter */
        public final int getIllustration() {
            return this.illustration;
        }

        /* renamed from: component6, reason: from getter */
        public final boolean getShowDivider() {
            return this.showDivider;
        }

        /* renamed from: component7, reason: from getter */
        public final PageView.Style getStyle() {
            return this.style;
        }

        public final Model copy(String title, String markdown, String caption, int captionSideImage, int illustration, boolean showDivider, PageView.Style style) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(style, "style");
            return new Model(title, markdown, caption, captionSideImage, illustration, showDivider, style);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Model)) {
                return false;
            }
            Model model = (Model) other;
            return Intrinsics.areEqual(this.title, model.title) && Intrinsics.areEqual(this.markdown, model.markdown) && Intrinsics.areEqual(this.caption, model.caption) && this.captionSideImage == model.captionSideImage && this.illustration == model.illustration && this.showDivider == model.showDivider && this.style == model.style;
        }

        public int hashCode() {
            int hashCode = this.title.hashCode() * 31;
            String str = this.markdown;
            int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.caption;
            return ((((((((hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.captionSideImage)) * 31) + Integer.hashCode(this.illustration)) * 31) + Boolean.hashCode(this.showDivider)) * 31) + this.style.hashCode();
        }

        public String toString() {
            return "Model(title=" + this.title + ", markdown=" + this.markdown + ", caption=" + this.caption + ", captionSideImage=" + this.captionSideImage + ", illustration=" + this.illustration + ", showDivider=" + this.showDivider + ", style=" + this.style + ")";
        }

        public Model(String title, String str, String str2, int i, int i2, boolean z, PageView.Style style) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(style, "style");
            this.title = title;
            this.markdown = str;
            this.caption = str2;
            this.captionSideImage = i;
            this.illustration = i2;
            this.showDivider = z;
            this.style = style;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getMarkdown() {
            return this.markdown;
        }

        public final String getCaption() {
            return this.caption;
        }

        public final int getCaptionSideImage() {
            return this.captionSideImage;
        }

        public final int getIllustration() {
            return this.illustration;
        }

        public final boolean getShowDivider() {
            return this.showDivider;
        }

        public /* synthetic */ Model(String str, String str2, String str3, int i, int i2, boolean z, PageView.Style style, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? null : str3, (i3 & 8) != 0 ? 0 : i, i2, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? PageView.Style.SECONDARY : style);
        }

        public final PageView.Style getStyle() {
            return this.style;
        }
    }

    /* compiled from: PageHeaderAdapter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Companion;", "", "<init>", "()V", "DIFF_CALLBACK", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/moneyfarm/ui/adapter/PageHeaderAdapter$Model;", "getDIFF_CALLBACK", "()Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DiffUtil.ItemCallback<Model> getDIFF_CALLBACK() {
            return PageHeaderAdapter.DIFF_CALLBACK;
        }
    }
}
