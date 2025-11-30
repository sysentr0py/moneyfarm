package com.moneyfarm.sections.transferin;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.ui.SelectionBaseView;
import com.moneyfarm.ui.common.CellSelectionType;
import com.moneyfarm.ui.common.FormCellSelectionDetailed;
import com.rudderstack.android.sdk.core.ReportManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: TransferPortfolioViewModel.kt */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0006H\u0016J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016¨\u0006\r"}, d2 = {"com/moneyfarm/sections/transferin/TransferPortfolioViewModel$getCells$addCell$1", "Lcom/moneyfarm/ui/common/FormCellSelectionDetailed;", "getHeader", "", "getText", "getIcon", "", "showChevronRight", "", ReportManager.METADATA_GZIP_KEY_IS_ENABLED, "onClick", "Lkotlin/Function0;", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferPortfolioViewModel$getCells$addCell$1 implements FormCellSelectionDetailed {
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ CharSequence $header;
    final /* synthetic */ int $icon;
    final /* synthetic */ int $portfoliosCount;
    final /* synthetic */ ProductEntity $product;
    final /* synthetic */ CharSequence $text;
    final /* synthetic */ TransferPortfolioViewModel this$0;

    /* compiled from: TransferPortfolioViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.IsaCash.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductEntity.IsaDiscretionary.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductEntity.SIPPDiscretionary.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronRight() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public TransferPortfolioViewModel$getCells$addCell$1(CharSequence charSequence, CharSequence charSequence2, int i, boolean z, TransferPortfolioViewModel transferPortfolioViewModel, int i2, ProductEntity productEntity) {
        this.$header = charSequence;
        this.$text = charSequence2;
        this.$icon = i;
        this.$enabled = z;
        this.this$0 = transferPortfolioViewModel;
        this.$portfoliosCount = i2;
        this.$product = productEntity;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: checked */
    public boolean getAccepted() {
        return super.getAccepted();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getBadge() {
        return super.getBadge();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public CharSequence getFooter() {
        return super.getFooter();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public SelectionBaseView.Style getSelectionViewStyle() {
        return super.getSelectionViewStyle();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed, com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getType */
    public CellSelectionType mo20870getType() {
        return super.mo20870getType();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public Function0<Unit> onClick() {
        final TransferPortfolioViewModel transferPortfolioViewModel = this.this$0;
        final int i = this.$portfoliosCount;
        final ProductEntity productEntity = this.$product;
        return new Function0() { // from class: com.moneyfarm.sections.transferin.TransferPortfolioViewModel$getCells$addCell$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit onClick$lambda$0;
                onClick$lambda$0 = TransferPortfolioViewModel$getCells$addCell$1.onClick$lambda$0(TransferPortfolioViewModel.this, i, productEntity);
                return onClick$lambda$0;
            }
        };
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    public CharSequence[] searchIn() {
        return super.searchIn();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showCheckbox() {
        return super.showCheckbox();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showChevronDown() {
        return super.showChevronDown();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public boolean showRadioButton() {
        return super.showRadioButton();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    public IconInterface stateIcon() {
        return super.stateIcon();
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getHeader, reason: from getter */
    public CharSequence get$header() {
        return this.$header;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: getText, reason: from getter */
    public CharSequence get$text() {
        return this.$text;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelection
    /* renamed from: getIcon, reason: from getter */
    public int get$icon() {
        return this.$icon;
    }

    @Override // com.moneyfarm.ui.common.FormCellSelectionDetailed
    /* renamed from: enabled, reason: from getter */
    public boolean get$enabled() {
        return this.$enabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onClick$lambda$0(TransferPortfolioViewModel transferPortfolioViewModel, int i, ProductEntity productEntity) {
        LiveEvent mAppRouterNavigationLiveEvent;
        ProductIntroType productIntroType;
        AppRoute.RouteTo routeToNewProductIntroPage;
        mAppRouterNavigationLiveEvent = transferPortfolioViewModel.getMAppRouterNavigationLiveEvent();
        if (i > 0) {
            routeToNewProductIntroPage = new AppRoute.RouteToAddMoneyTransfer(productEntity, null, 2, null);
        } else {
            int i2 = WhenMappings.$EnumSwitchMapping$0[productEntity.ordinal()];
            if (i2 == 1) {
                productIntroType = ProductIntroType.ISA_CASH;
            } else if (i2 == 2) {
                productIntroType = ProductIntroType.ISA;
            } else if (i2 == 3) {
                productIntroType = ProductIntroType.JISA;
            } else if (i2 == 4) {
                productIntroType = ProductIntroType.SIPP;
            } else {
                throw new IllegalStateException("Unhandled product type: " + productEntity);
            }
            routeToNewProductIntroPage = new AppRoute.RouteToNewProductIntroPage(productIntroType, null, null, null, 14, null);
        }
        mAppRouterNavigationLiveEvent.setValue(routeToNewProductIntroPage);
        return Unit.INSTANCE;
    }
}
