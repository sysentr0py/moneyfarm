package com.moneyfarm.ui.portfolio;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategoryNewBinding;
import com.moneyfarm.databinding.EntryPortfolioPreviewAssetCategorySubcomponentBinding;
import com.moneyfarm.databinding.UiComponentPortfolioComponentsBreakdownViewBinding;
import com.moneyfarm.designSystem.R;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.FloatExtensions;
import com.moneyfarm.domain.entities.portfolio.PortfolioComponentEntity;
import com.moneyfarm.ds.DSExtensionsKt;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.sections.thematics.models.ThemeType;
import com.moneyfarm.ui.BarChartView;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView;
import defpackage.isNotAttached;
import io.sentry.Session;
import io.sentry.protocol.Request;
import io.sentry.rrweb.RRWebVideoEvent;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioComponentsBreakdownView.kt */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0003\u0018\u0019\u001aB\u001d\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fJ\u0016\u0010\u0011\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002J \u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0010H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "binding", "Lcom/moneyfarm/databinding/UiComponentPortfolioComponentsBreakdownViewBinding;", "setup", "", "header", "", "components", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "setupComponents", "addSummaryDescription", "inflater", "Landroid/view/LayoutInflater;", RRWebVideoEvent.JsonKeys.CONTAINER, "Landroid/view/ViewGroup;", "component", "ItemUI", "ItemSubComponentUI", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class PortfolioComponentsBreakdownView extends FrameLayout {
    public static final String CORE_COMPONENT_ID = "CORE";
    public static final String SATELLITES_COMPONENT_ID = "satellites";
    private final UiComponentPortfolioComponentsBreakdownViewBinding binding;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PortfolioComponentsBreakdownView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioComponentsBreakdownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        UiComponentPortfolioComponentsBreakdownViewBinding inflate = UiComponentPortfolioComponentsBreakdownViewBinding.inflate(LayoutInflater.from(context), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public /* synthetic */ PortfolioComponentsBreakdownView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void setup$default(PortfolioComponentsBreakdownView portfolioComponentsBreakdownView, String str, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        portfolioComponentsBreakdownView.setup(str, list);
    }

    public final void setup(String header, List<ItemUI> components) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(components, "components");
        TextView compositionBreakdownTitle = this.binding.compositionBreakdownTitle;
        Intrinsics.checkNotNullExpressionValue(compositionBreakdownTitle, "compositionBreakdownTitle");
        DSExtensionsKt.setTextAndHideIfEmpty(compositionBreakdownTitle, header);
        setupComponents(components);
    }

    private final void setupComponents(List<ItemUI> components) {
        BarChartView barChartView = this.binding.compositionBreakdownBarChart;
        List<ItemUI> list = components;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (ItemUI itemUI : list) {
            arrayList.add(new BarChartView.CompositionEntity(itemUI.getWeight(), itemUI.getColorRes()));
        }
        BarChartView.setup$default(barChartView, arrayList, 0, 2, null);
        this.binding.compositionBreakdownBarChartSummary.removeAllViews();
        LayoutInflater from = LayoutInflater.from(getContext());
        for (ItemUI itemUI2 : list) {
            LinearLayout compositionBreakdownBarChartSummary = this.binding.compositionBreakdownBarChartSummary;
            Intrinsics.checkNotNullExpressionValue(compositionBreakdownBarChartSummary, "compositionBreakdownBarChartSummary");
            Intrinsics.checkNotNull(from);
            addSummaryDescription(from, compositionBreakdownBarChartSummary, itemUI2);
        }
    }

    private final void addSummaryDescription(LayoutInflater inflater, ViewGroup container, ItemUI component) {
        EntryPortfolioPreviewAssetCategoryNewBinding inflate = EntryPortfolioPreviewAssetCategoryNewBinding.inflate(inflater, container, false);
        inflate.getRoot().setCardBackgroundColor(0);
        inflate.assetCategoryColorBar.setBackgroundResource(component.getColorRes());
        inflate.assetCategoryLabel.setText(component.getTitle());
        final Function1<Context, Unit> infoHandler = component.getInfoHandler();
        if (infoHandler != null) {
            ImageView assetCategoryIcon = inflate.assetCategoryIcon;
            Intrinsics.checkNotNullExpressionValue(assetCategoryIcon, "assetCategoryIcon");
            DSExtensionsKt.setUniconsIconAndHideIfEmpty(assetCategoryIcon, HugeIcons.INSTANCE.getIcon("information-circle"), 16, 0, R.color.InterfaceNeutralRegular);
            inflate.assetCategoryContainer.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PortfolioComponentsBreakdownView.addSummaryDescription$lambda$8$lambda$7$lambda$4$lambda$3(Function1.this, view);
                }
            });
        }
        inflate.subComponentsList.removeAllViews();
        List<ItemSubComponentUI> subcomponents = component.getSubcomponents();
        if (subcomponents != null) {
            for (ItemSubComponentUI itemSubComponentUI : subcomponents) {
                EntryPortfolioPreviewAssetCategorySubcomponentBinding inflate2 = EntryPortfolioPreviewAssetCategorySubcomponentBinding.inflate(inflater, inflate.subComponentsList, true);
                inflate2.illustration.setImageResource(itemSubComponentUI.getImageRes());
                inflate2.label.setText(itemSubComponentUI.getTitle());
                inflate2.value.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(itemSubComponentUI.getWeight()));
            }
        }
        inflate.assetCategoryValue.setText(MfStringUtils.INSTANCE.formatRoundPercentageHalfEven(component.getWeight()));
        container.addView(inflate.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSummaryDescription$lambda$8$lambda$7$lambda$4$lambda$3(Function1 function1, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        function1.invoke(context);
    }

    /* compiled from: PortfolioComponentsBreakdownView.kt */
    @Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011BE\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u000b\u001a\u00020\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0013J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\t\u0010#\u001a\u00020\fHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003J[\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\b\b\u0003\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010)\u001a\u00020\fHÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u001f\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u000b\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001e¨\u0006+"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "", "id", "", "weight", "", "title", "infoHandler", "Lkotlin/Function1;", "Landroid/content/Context;", "", "colorRes", "", "subcomponents", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemSubComponentUI;", "<init>", "(Ljava/lang/String;FLjava/lang/String;Lkotlin/jvm/functions/Function1;ILjava/util/List;)V", "description", "(Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getId", "()Ljava/lang/String;", "getWeight", "()F", "getTitle", "getInfoHandler", "()Lkotlin/jvm/functions/Function1;", "getColorRes", "()I", "getSubcomponents", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ItemUI {
        public static final int $stable = 8;
        private final int colorRes;
        private final String id;
        private final Function1<Context, Unit> infoHandler;
        private final List<ItemSubComponentUI> subcomponents;
        private final String title;
        private final float weight;

        public static /* synthetic */ ItemUI copy$default(ItemUI itemUI, String str, float f, String str2, Function1 function1, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itemUI.id;
            }
            if ((i2 & 2) != 0) {
                f = itemUI.weight;
            }
            if ((i2 & 4) != 0) {
                str2 = itemUI.title;
            }
            if ((i2 & 8) != 0) {
                function1 = itemUI.infoHandler;
            }
            if ((i2 & 16) != 0) {
                i = itemUI.colorRes;
            }
            if ((i2 & 32) != 0) {
                list = itemUI.subcomponents;
            }
            int i3 = i;
            List list2 = list;
            return itemUI.copy(str, f, str2, function1, i3, list2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public final Function1<Context, Unit> component4() {
            return this.infoHandler;
        }

        /* renamed from: component5, reason: from getter */
        public final int getColorRes() {
            return this.colorRes;
        }

        public final List<ItemSubComponentUI> component6() {
            return this.subcomponents;
        }

        public final ItemUI copy(String id, float weight, String title, Function1<? super Context, Unit> infoHandler, int colorRes, List<ItemSubComponentUI> subcomponents) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new ItemUI(id, weight, title, infoHandler, colorRes, subcomponents);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemUI)) {
                return false;
            }
            ItemUI itemUI = (ItemUI) other;
            return Intrinsics.areEqual(this.id, itemUI.id) && Float.compare(this.weight, itemUI.weight) == 0 && Intrinsics.areEqual(this.title, itemUI.title) && Intrinsics.areEqual(this.infoHandler, itemUI.infoHandler) && this.colorRes == itemUI.colorRes && Intrinsics.areEqual(this.subcomponents, itemUI.subcomponents);
        }

        public int hashCode() {
            int hashCode = ((((this.id.hashCode() * 31) + Float.hashCode(this.weight)) * 31) + this.title.hashCode()) * 31;
            Function1<Context, Unit> function1 = this.infoHandler;
            int hashCode2 = (((hashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + Integer.hashCode(this.colorRes)) * 31;
            List<ItemSubComponentUI> list = this.subcomponents;
            return hashCode2 + (list != null ? list.hashCode() : 0);
        }

        public String toString() {
            return "ItemUI(id=" + this.id + ", weight=" + this.weight + ", title=" + this.title + ", infoHandler=" + this.infoHandler + ", colorRes=" + this.colorRes + ", subcomponents=" + this.subcomponents + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public ItemUI(String id, float f, String title, Function1<? super Context, Unit> function1, int i, List<ItemSubComponentUI> list) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.weight = f;
            this.title = title;
            this.infoHandler = function1;
            this.colorRes = i;
            this.subcomponents = list;
        }

        public /* synthetic */ ItemUI(String str, float f, String str2, Function1 function1, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, str2, (Function1<? super Context, Unit>) ((i2 & 8) != 0 ? null : function1), i, (List<ItemSubComponentUI>) ((i2 & 32) != 0 ? null : list));
        }

        public final String getId() {
            return this.id;
        }

        public final float getWeight() {
            return this.weight;
        }

        public final String getTitle() {
            return this.title;
        }

        public final Function1<Context, Unit> getInfoHandler() {
            return this.infoHandler;
        }

        public final int getColorRes() {
            return this.colorRes;
        }

        public final List<ItemSubComponentUI> getSubcomponents() {
            return this.subcomponents;
        }

        public /* synthetic */ ItemUI(String str, float f, String str2, String str3, int i, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, f, str2, str3, i, (List<ItemSubComponentUI>) ((i2 & 32) != 0 ? null : list));
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public ItemUI(String id, float f, final String title, final String description, int i, List<ItemSubComponentUI> list) {
            this(id, f, title, (Function1<? super Context, Unit>) new Function1() { // from class: com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$ItemUI$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit _init_$lambda$4;
                    _init_$lambda$4 = PortfolioComponentsBreakdownView.ItemUI._init_$lambda$4(title, description, (Context) obj);
                    return _init_$lambda$4;
                }
            }, i, list);
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$4(String str, String str2, Context context) {
            FragmentManager supportFragmentManager;
            Intrinsics.checkNotNullParameter(context, "context");
            FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
            if (parentFragmentActivity != null && (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) != null) {
                BottomSheetContent text = BottomSheetContent.setUniconsIconWithRoundBG$default(new BottomSheetContent(context), HugeIcons.INSTANCE.getIcon("book-open-01"), null, 2, null).setHeader(str).setText(CommonUtils.INSTANCE.fromHtmlCompat(str2));
                final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
                BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Primary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$ItemUI$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        BottomSheetDialog.this.dismiss();
                    }
                }, 4, null);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: PortfolioComponentsBreakdownView.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\bHÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0003\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\bHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemSubComponentUI;", "", "id", "", "weight", "", "title", "imageRes", "", "<init>", "(Ljava/lang/String;FLjava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getWeight", "()F", "getTitle", "getImageRes", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* data */ class ItemSubComponentUI {
        public static final int $stable = 0;
        private final String id;
        private final int imageRes;
        private final String title;
        private final float weight;

        public static /* synthetic */ ItemSubComponentUI copy$default(ItemSubComponentUI itemSubComponentUI, String str, float f, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = itemSubComponentUI.id;
            }
            if ((i2 & 2) != 0) {
                f = itemSubComponentUI.weight;
            }
            if ((i2 & 4) != 0) {
                str2 = itemSubComponentUI.title;
            }
            if ((i2 & 8) != 0) {
                i = itemSubComponentUI.imageRes;
            }
            return itemSubComponentUI.copy(str, f, str2, i);
        }

        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final float getWeight() {
            return this.weight;
        }

        /* renamed from: component3, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* renamed from: component4, reason: from getter */
        public final int getImageRes() {
            return this.imageRes;
        }

        public final ItemSubComponentUI copy(String id, float weight, String title, int imageRes) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            return new ItemSubComponentUI(id, weight, title, imageRes);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ItemSubComponentUI)) {
                return false;
            }
            ItemSubComponentUI itemSubComponentUI = (ItemSubComponentUI) other;
            return Intrinsics.areEqual(this.id, itemSubComponentUI.id) && Float.compare(this.weight, itemSubComponentUI.weight) == 0 && Intrinsics.areEqual(this.title, itemSubComponentUI.title) && this.imageRes == itemSubComponentUI.imageRes;
        }

        public int hashCode() {
            return (((((this.id.hashCode() * 31) + Float.hashCode(this.weight)) * 31) + this.title.hashCode()) * 31) + Integer.hashCode(this.imageRes);
        }

        public String toString() {
            return "ItemSubComponentUI(id=" + this.id + ", weight=" + this.weight + ", title=" + this.title + ", imageRes=" + this.imageRes + ")";
        }

        public ItemSubComponentUI(String id, float f, String title, int i) {
            Intrinsics.checkNotNullParameter(id, "id");
            Intrinsics.checkNotNullParameter(title, "title");
            this.id = id;
            this.weight = f;
            this.title = title;
            this.imageRes = i;
        }

        public final String getId() {
            return this.id;
        }

        public final int getImageRes() {
            return this.imageRes;
        }

        public final String getTitle() {
            return this.title;
        }

        public final float getWeight() {
            return this.weight;
        }
    }

    /* compiled from: PortfolioComponentsBreakdownView.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$Companion;", "", "<init>", "()V", "CORE_COMPONENT_ID", "", "SATELLITES_COMPONENT_ID", "uiModelFromComponentEntities", "", "Lcom/moneyfarm/ui/portfolio/PortfolioComponentsBreakdownView$ItemUI;", "components", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioComponentEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v14, types: [com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$ItemUI[], java.lang.Object[]] */
        /* JADX WARN: Type inference failed for: r6v2, types: [com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$ItemUI] */
        public final List<ItemUI> uiModelFromComponentEntities(List<PortfolioComponentEntity> components) {
            Intrinsics.checkNotNullParameter(components, "components");
            if (components.isEmpty()) {
                return CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : components) {
                if (((PortfolioComponentEntity) obj).getType() == PortfolioComponentEntity.ComponentType.Satellite) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                PortfolioComponentEntity portfolioComponentEntity = (PortfolioComponentEntity) it.next();
                ThemeType fromId = ThemeType.INSTANCE.fromId(portfolioComponentEntity.getId());
                ItemSubComponentUI itemSubComponentUI = fromId != null ? new ItemSubComponentUI(portfolioComponentEntity.getId(), FloatExtensions.INSTANCE.round(portfolioComponentEntity.getWeight(), 2), MfS.INSTANCE.smithers("thematics.theme." + portfolioComponentEntity.getId() + ".name", new MfSParam[0]), isNotAttached.getIllustration(fromId)) : null;
                if (itemSubComponentUI != null) {
                    arrayList2.add(itemSubComponentUI);
                }
            }
            final Comparator comparator = new Comparator() { // from class: com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$Companion$uiModelFromComponentEntities$$inlined$compareByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Float.valueOf(((PortfolioComponentsBreakdownView.ItemSubComponentUI) t2).getWeight()), Float.valueOf(((PortfolioComponentsBreakdownView.ItemSubComponentUI) t).getWeight()));
                }
            };
            List sortedWith = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.moneyfarm.ui.portfolio.PortfolioComponentsBreakdownView$Companion$uiModelFromComponentEntities$$inlined$thenBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    int compare = comparator.compare(t, t2);
                    return compare != 0 ? compare : ComparisonsKt.compareValues(((PortfolioComponentsBreakdownView.ItemSubComponentUI) t).getTitle(), ((PortfolioComponentsBreakdownView.ItemSubComponentUI) t2).getTitle());
                }
            });
            List list = sortedWith;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList3.add(Float.valueOf(((ItemSubComponentUI) it2.next()).getWeight()));
            }
            float sumOfFloat = CollectionsKt.sumOfFloat(arrayList3);
            ?? r1 = new ItemUI[2];
            r1[0] = new ItemUI(PortfolioComponentsBreakdownView.CORE_COMPONENT_ID, 1 - sumOfFloat, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17379xfa142515(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17378x5b1a6051(), new MfSParam[0]), R.color.ChartStackedPrimary, (List) null, 32, (DefaultConstructorMarker) null);
            r1[1] = sumOfFloat > 0.0f ? new ItemUI(PortfolioComponentsBreakdownView.SATELLITES_COMPONENT_ID, sumOfFloat, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17381xd4bf094a(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m17380x2017a17c(), new MfSParam[0]), R.color.ChartStackedSecondary, (List<ItemSubComponentUI>) sortedWith) : null;
            return CollectionsKt.listOfNotNull((Object[]) r1);
        }
    }
}
