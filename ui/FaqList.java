package com.moneyfarm.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.R;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.UiComponentFaqItemBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.Unicons;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FaqList;
import com.rudderstack.android.sdk.core.MessageType;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqList.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0019B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ \u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0018\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0018H\u0002¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/FaqList;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "setItems", "", "dismissLabel", "", "items", "", "Lcom/moneyfarm/ui/FaqList$Item;", "inflateFaqItem", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "item", "Lcom/moneyfarm/ui/FaqList$Item$Faq;", "inflateReadMoreItem", "Lcom/moneyfarm/ui/FaqList$Item$ReadMore;", "Item", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class FaqList extends LinearLayout {
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FaqList(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FaqList(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FaqList(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(1);
        setClipToOutline(true);
        setDividerDrawable(AppCompatResources.getDrawable(context, R.drawable.divider_light_1dp));
        setShowDividers(2);
        setBackground(AppCompatResources.getDrawable(context, R.drawable.card_slice_single));
        setForeground(AppCompatResources.getDrawable(context, R.drawable.card_foreground_border));
    }

    public /* synthetic */ FaqList(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void setItems(String dismissLabel, List<? extends Item> items) {
        View inflateReadMoreItem;
        Intrinsics.checkNotNullParameter(dismissLabel, "dismissLabel");
        Intrinsics.checkNotNullParameter(items, "items");
        removeAllViews();
        LayoutInflater from = LayoutInflater.from(getContext());
        for (Item item : items) {
            if (item instanceof Item.Faq) {
                Intrinsics.checkNotNull(from);
                inflateReadMoreItem = inflateFaqItem(from, dismissLabel, (Item.Faq) item);
            } else {
                if (!(item instanceof Item.ReadMore)) {
                    throw new NoWhenBranchMatchedException();
                }
                Intrinsics.checkNotNull(from);
                inflateReadMoreItem = inflateReadMoreItem(from, (Item.ReadMore) item);
            }
            addView(inflateReadMoreItem);
        }
    }

    private final View inflateFaqItem(LayoutInflater inflater, final String dismissLabel, final Item.Faq item) {
        UiComponentFaqItemBinding inflate = UiComponentFaqItemBinding.inflate(inflater, this, false);
        inflate.label.setText(item.getLabel());
        ImageView imageView = inflate.icon;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("help-circle");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context, Unicons.Common.InfoCircle.getSize(), 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, 4, null));
        inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.FaqList$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqList.inflateFaqItem$lambda$5$lambda$4(FaqList.this, item, dismissLabel, view);
            }
        });
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateFaqItem$lambda$5$lambda$4(FaqList faqList, Item.Faq faq, String str, View view) {
        FragmentManager supportFragmentManager;
        Context context = faqList.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
        if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
            return;
        }
        Function0<Unit> track = faq.getTrack();
        if (track != null) {
            track.invoke();
        }
        Context context2 = faqList.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context2), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(faq.getLabel()).setText(faq.getDescription());
        final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
        BottomSheetContent.setButton$default(text, str, ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.FaqList$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BottomSheetDialog.this.dismiss();
            }
        }, 4, null);
    }

    private final View inflateReadMoreItem(LayoutInflater inflater, final Item.ReadMore item) {
        UiComponentFaqItemBinding inflate = UiComponentFaqItemBinding.inflate(inflater, this, false);
        inflate.label.setText(item.getLabel());
        ImageView imageView = inflate.icon;
        HugeIcons icon = HugeIcons.INSTANCE.getIcon("arrow-right-01");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        imageView.setImageDrawable(IconInterface.drawable$default(icon, context, Unicons.Common.AngleRight.getSize(), 0, com.moneyfarm.designSystem.R.color.InterfaceNeutralStrong, 4, null));
        inflate.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.FaqList$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqList.inflateReadMoreItem$lambda$7$lambda$6(FaqList.Item.ReadMore.this, this, view);
            }
        });
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void inflateReadMoreItem$lambda$7$lambda$6(Item.ReadMore readMore, FaqList faqList, View view) {
        Function0<Unit> track = readMore.getTrack();
        if (track != null) {
            track.invoke();
        }
        CommonUtils.Companion companion = CommonUtils.INSTANCE;
        Context context = faqList.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonUtils.Companion.startUrlCustomTab$default(companion, context, readMore.getUrl(), false, false, false, 0L, 60, null);
    }

    /* compiled from: FaqList.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/FaqList$Item;", "", "label", "", "<init>", "(Ljava/lang/String;)V", "getLabel", "()Ljava/lang/String;", "Faq", "ReadMore", "Lcom/moneyfarm/ui/FaqList$Item$Faq;", "Lcom/moneyfarm/ui/FaqList$Item$ReadMore;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static abstract class Item {
        public static final int $stable = 0;
        private final String label;

        public /* synthetic */ Item(String str, DefaultConstructorMarker defaultConstructorMarker) {
            this(str);
        }

        private Item(String str) {
            this.label = str;
        }

        public String getLabel() {
            return this.label;
        }

        /* compiled from: FaqList.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/FaqList$Item$Faq;", "Lcom/moneyfarm/ui/FaqList$Item;", "label", "", "description", MessageType.TRACK, "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getDescription", "getTrack", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class Faq extends Item {
            public static final int $stable = 0;
            private final String description;
            private final String label;
            private final Function0<Unit> track;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Faq copy$default(Faq faq, String str, String str2, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = faq.label;
                }
                if ((i & 2) != 0) {
                    str2 = faq.description;
                }
                if ((i & 4) != 0) {
                    function0 = faq.track;
                }
                return faq.copy(str, str2, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getDescription() {
                return this.description;
            }

            public final Function0<Unit> component3() {
                return this.track;
            }

            public final Faq copy(String label, String description, Function0<Unit> track) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(description, "description");
                return new Faq(label, description, track);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Faq)) {
                    return false;
                }
                Faq faq = (Faq) other;
                return Intrinsics.areEqual(this.label, faq.label) && Intrinsics.areEqual(this.description, faq.description) && Intrinsics.areEqual(this.track, faq.track);
            }

            public int hashCode() {
                int hashCode = ((this.label.hashCode() * 31) + this.description.hashCode()) * 31;
                Function0<Unit> function0 = this.track;
                return hashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                return "Faq(label=" + this.label + ", description=" + this.description + ", track=" + this.track + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Faq(String label, String description, Function0<Unit> function0) {
                super(label, null);
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(description, "description");
                this.label = label;
                this.description = description;
                this.track = function0;
            }

            public /* synthetic */ Faq(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : function0);
            }

            public final String getDescription() {
                return this.description;
            }

            @Override // com.moneyfarm.ui.FaqList.Item
            public String getLabel() {
                return this.label;
            }

            public final Function0<Unit> getTrack() {
                return this.track;
            }
        }

        /* compiled from: FaqList.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/moneyfarm/ui/FaqList$Item$ReadMore;", "Lcom/moneyfarm/ui/FaqList$Item;", "label", "", "url", MessageType.TRACK, "Lkotlin/Function0;", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "getLabel", "()Ljava/lang/String;", "getUrl", "getTrack", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "component3", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes11.dex */
        public static final /* data */ class ReadMore extends Item {
            public static final int $stable = 0;
            private final String label;
            private final Function0<Unit> track;
            private final String url;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ ReadMore copy$default(ReadMore readMore, String str, String str2, Function0 function0, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = readMore.label;
                }
                if ((i & 2) != 0) {
                    str2 = readMore.url;
                }
                if ((i & 4) != 0) {
                    function0 = readMore.track;
                }
                return readMore.copy(str, str2, function0);
            }

            /* renamed from: component1, reason: from getter */
            public final String getLabel() {
                return this.label;
            }

            /* renamed from: component2, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final Function0<Unit> component3() {
                return this.track;
            }

            public final ReadMore copy(String label, String url, Function0<Unit> track) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(url, "url");
                return new ReadMore(label, url, track);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ReadMore)) {
                    return false;
                }
                ReadMore readMore = (ReadMore) other;
                return Intrinsics.areEqual(this.label, readMore.label) && Intrinsics.areEqual(this.url, readMore.url) && Intrinsics.areEqual(this.track, readMore.track);
            }

            public int hashCode() {
                int hashCode = ((this.label.hashCode() * 31) + this.url.hashCode()) * 31;
                Function0<Unit> function0 = this.track;
                return hashCode + (function0 == null ? 0 : function0.hashCode());
            }

            public String toString() {
                return "ReadMore(label=" + this.label + ", url=" + this.url + ", track=" + this.track + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ReadMore(String label, String url, Function0<Unit> function0) {
                super(label, null);
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(url, "url");
                this.label = label;
                this.url = url;
                this.track = function0;
            }

            public /* synthetic */ ReadMore(String str, String str2, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(str, str2, (i & 4) != 0 ? null : function0);
            }

            @Override // com.moneyfarm.ui.FaqList.Item
            public String getLabel() {
                return this.label;
            }

            public final Function0<Unit> getTrack() {
                return this.track;
            }

            public final String getUrl() {
                return this.url;
            }
        }
    }
}
