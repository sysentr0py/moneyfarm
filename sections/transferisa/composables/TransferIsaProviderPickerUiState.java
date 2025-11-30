package com.moneyfarm.sections.transferisa.composables;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.PagingData;
import com.moneyfarm.domain.entities.provider.ProviderEntity;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* compiled from: TransferIsaProviderPicker.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\u0014\b\u0002\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/moneyfarm/sections/transferisa/composables/TransferIsaProviderPickerUiState;", "", "queryPlaceholder", "", "queryValue", "errorTitle", "errorText", "errorRetryLabel", "providers", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "Lcom/moneyfarm/domain/entities/provider/ProviderEntity;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlinx/coroutines/flow/Flow;)V", "getQueryPlaceholder", "()Ljava/lang/String;", "getQueryValue", "getErrorTitle", "getErrorText", "getErrorRetryLabel", "getProviders", "()Lkotlinx/coroutines/flow/Flow;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", Request.JsonKeys.OTHER, "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final /* data */ class TransferIsaProviderPickerUiState {
    public static final int $stable = 8;
    private final String errorRetryLabel;
    private final String errorText;
    private final String errorTitle;
    private final Flow<PagingData<ProviderEntity>> providers;
    private final String queryPlaceholder;
    private final String queryValue;

    public static /* synthetic */ TransferIsaProviderPickerUiState copy$default(TransferIsaProviderPickerUiState transferIsaProviderPickerUiState, String str, String str2, String str3, String str4, String str5, Flow flow, int i, Object obj) {
        if ((i & 1) != 0) {
            str = transferIsaProviderPickerUiState.queryPlaceholder;
        }
        if ((i & 2) != 0) {
            str2 = transferIsaProviderPickerUiState.queryValue;
        }
        if ((i & 4) != 0) {
            str3 = transferIsaProviderPickerUiState.errorTitle;
        }
        if ((i & 8) != 0) {
            str4 = transferIsaProviderPickerUiState.errorText;
        }
        if ((i & 16) != 0) {
            str5 = transferIsaProviderPickerUiState.errorRetryLabel;
        }
        if ((i & 32) != 0) {
            flow = transferIsaProviderPickerUiState.providers;
        }
        String str6 = str5;
        Flow flow2 = flow;
        return transferIsaProviderPickerUiState.copy(str, str2, str3, str4, str6, flow2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getQueryPlaceholder() {
        return this.queryPlaceholder;
    }

    /* renamed from: component2, reason: from getter */
    public final String getQueryValue() {
        return this.queryValue;
    }

    /* renamed from: component3, reason: from getter */
    public final String getErrorTitle() {
        return this.errorTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final String getErrorText() {
        return this.errorText;
    }

    /* renamed from: component5, reason: from getter */
    public final String getErrorRetryLabel() {
        return this.errorRetryLabel;
    }

    public final Flow<PagingData<ProviderEntity>> component6() {
        return this.providers;
    }

    public final TransferIsaProviderPickerUiState copy(String queryPlaceholder, String queryValue, String errorTitle, String errorText, String errorRetryLabel, Flow<PagingData<ProviderEntity>> providers) {
        Intrinsics.checkNotNullParameter(queryPlaceholder, "queryPlaceholder");
        Intrinsics.checkNotNullParameter(queryValue, "queryValue");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(errorRetryLabel, "errorRetryLabel");
        Intrinsics.checkNotNullParameter(providers, "providers");
        return new TransferIsaProviderPickerUiState(queryPlaceholder, queryValue, errorTitle, errorText, errorRetryLabel, providers);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransferIsaProviderPickerUiState)) {
            return false;
        }
        TransferIsaProviderPickerUiState transferIsaProviderPickerUiState = (TransferIsaProviderPickerUiState) other;
        return Intrinsics.areEqual(this.queryPlaceholder, transferIsaProviderPickerUiState.queryPlaceholder) && Intrinsics.areEqual(this.queryValue, transferIsaProviderPickerUiState.queryValue) && Intrinsics.areEqual(this.errorTitle, transferIsaProviderPickerUiState.errorTitle) && Intrinsics.areEqual(this.errorText, transferIsaProviderPickerUiState.errorText) && Intrinsics.areEqual(this.errorRetryLabel, transferIsaProviderPickerUiState.errorRetryLabel) && Intrinsics.areEqual(this.providers, transferIsaProviderPickerUiState.providers);
    }

    public int hashCode() {
        return (((((((((this.queryPlaceholder.hashCode() * 31) + this.queryValue.hashCode()) * 31) + this.errorTitle.hashCode()) * 31) + this.errorText.hashCode()) * 31) + this.errorRetryLabel.hashCode()) * 31) + this.providers.hashCode();
    }

    public String toString() {
        return "TransferIsaProviderPickerUiState(queryPlaceholder=" + this.queryPlaceholder + ", queryValue=" + this.queryValue + ", errorTitle=" + this.errorTitle + ", errorText=" + this.errorText + ", errorRetryLabel=" + this.errorRetryLabel + ", providers=" + this.providers + ")";
    }

    public TransferIsaProviderPickerUiState(String queryPlaceholder, String queryValue, String errorTitle, String errorText, String errorRetryLabel, Flow<PagingData<ProviderEntity>> providers) {
        Intrinsics.checkNotNullParameter(queryPlaceholder, "queryPlaceholder");
        Intrinsics.checkNotNullParameter(queryValue, "queryValue");
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorText, "errorText");
        Intrinsics.checkNotNullParameter(errorRetryLabel, "errorRetryLabel");
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.queryPlaceholder = queryPlaceholder;
        this.queryValue = queryValue;
        this.errorTitle = errorTitle;
        this.errorText = errorText;
        this.errorRetryLabel = errorRetryLabel;
        this.providers = providers;
    }

    public final String getQueryPlaceholder() {
        return this.queryPlaceholder;
    }

    public final String getQueryValue() {
        return this.queryValue;
    }

    public final String getErrorTitle() {
        return this.errorTitle;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public final String getErrorRetryLabel() {
        return this.errorRetryLabel;
    }

    public final Flow<PagingData<ProviderEntity>> getProviders() {
        return this.providers;
    }
}
