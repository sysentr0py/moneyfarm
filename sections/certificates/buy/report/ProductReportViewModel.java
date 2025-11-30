package com.moneyfarm.sections.certificates.buy.report;

import android.app.Application;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.ReportRepository;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.report.models.ProductReportState;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductReportViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0018J\u001c\u0010\u001d\u001a\u00020\u000f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\""}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/report/ProductReportViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", ProductIntroRoute.ProductIntroConfirmation.APPLICATION, "Landroid/app/Application;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "reportRepository", "Lcom/moneyfarm/domain/repository/ReportRepository;", "<init>", "(Landroid/os/Bundle;Landroid/app/Application;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/repository/ReportRepository;)V", "_productReportStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState;", "productReportStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductReportStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "state", "getState", "()Lcom/moneyfarm/sections/certificates/buy/report/models/ProductReportState;", "generatePdf", "", "onChangeCheckboxState", "isChecked", "", "onClickConfirm", "buildInitialState", "complexProduct", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "orderId", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductReportViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductReportState> _productReportStateFlow;
    private final Application application;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final StateFlow<ProductReportState> productReportStateFlow;
    private final ReportRepository reportRepository;

    public ProductReportViewModel(Bundle bundle, Application application, NavigationFlow<GsRoute> navigationFlow, ReportRepository reportRepository) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(reportRepository, "reportRepository");
        this.application = application;
        this.navigationFlow = navigationFlow;
        this.reportRepository = reportRepository;
        MutableStateFlow<ProductReportState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildInitialState(bundle != null ? (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(bundle, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class)) : null, bundle != null ? bundle.getString(GsRoute.TRADING_ORDER_ID_KEY) : null));
        this._productReportStateFlow = MutableStateFlow;
        this.productReportStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<ProductReportState> getProductReportStateFlow() {
        return this.productReportStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductReportState getState() {
        return this._productReportStateFlow.getValue();
    }

    public final void generatePdf() {
        ProductReportState value;
        MutableStateFlow<ProductReportState> mutableStateFlow = this._productReportStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ProductReportState.copy$default(value, null, null, ProductReportState.PdfState.Loading.INSTANCE, null, null, false, 59, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductReportViewModel$generatePdf$2(this, null), 3, null);
    }

    public final void onChangeCheckboxState(boolean isChecked) {
        MutableStateFlow<ProductReportState> mutableStateFlow = this._productReportStateFlow;
        while (true) {
            ProductReportState value = mutableStateFlow.getValue();
            boolean z = isChecked;
            if (mutableStateFlow.compareAndSet(value, ProductReportState.copy$default(value, null, null, null, null, null, z, 31, null))) {
                return;
            } else {
                isChecked = z;
            }
        }
    }

    public final void onClickConfirm() {
        String reportId;
        ProductReportState value;
        if (getState().isChecked() && (reportId = getState().getReportId()) != null) {
            MutableStateFlow<ProductReportState> mutableStateFlow = this._productReportStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ProductReportState.copy$default(value, null, null, ProductReportState.PdfState.Loading.INSTANCE, null, null, false, 59, null)));
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductReportViewModel$onClickConfirm$2(this, reportId, null), 3, null);
        }
    }

    private final ProductReportState buildInitialState(DetailedInstrumentEntity complexProduct, String orderId) {
        if (complexProduct == null || orderId == null) {
            throw new IllegalStateException("product portfolioId and quantity are mandatory".toString());
        }
        return new ProductReportState(complexProduct, orderId, null, null, null, false, 60, null);
    }
}
