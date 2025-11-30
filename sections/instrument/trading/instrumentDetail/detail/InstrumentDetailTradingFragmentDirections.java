package com.moneyfarm.sections.instrument.trading.instrumentDetail.detail;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.navigation.NavDirections;
import com.moneyfarm.R;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.sections.instrument.model.StockDetailUIModel;
import com.moneyfarm.sections.instrument.trading.model.InstrumentTradingFlowTypeUI;
import com.moneyfarm.sections.instrument.trading.model.OrderExpiryConfigModel;
import com.moneyfarm.sections.instrument.trading.model.StockDetailResultUIModel;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashMap;
import org.apache.commons.text.StringSubstitutor;

/* loaded from: classes10.dex */
public class InstrumentDetailTradingFragmentDirections {
    private InstrumentDetailTradingFragmentDirections() {
    }

    public static ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment(StockDetailResultUIModel stockDetailResultUIModel, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        return new ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment(stockDetailResultUIModel, stockDetailUIModel, instrumentTradingFlowTypeUI);
    }

    public static ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment(BigDecimal bigDecimal, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
        return new ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment(bigDecimal, stockDetailUIModel, instrumentTradingFlowTypeUI);
    }

    public static ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment(OrderExpiryConfigModel orderExpiryConfigModel, AssetTypeEntity assetTypeEntity) {
        return new ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment(orderExpiryConfigModel, assetTypeEntity);
    }

    public static ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment(PortfolioTypeEntity portfolioTypeEntity, boolean z) {
        return new ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment(portfolioTypeEntity, z);
    }

    /* loaded from: classes10.dex */
    public static class ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment implements NavDirections {
        private final HashMap arguments;

        private ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment(StockDetailResultUIModel stockDetailResultUIModel, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (stockDetailResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
            }
            hashMap.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("stock_detail", stockDetailUIModel);
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("type", instrumentTradingFlowTypeUI);
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment setResult(StockDetailResultUIModel stockDetailResultUIModel) {
            if (stockDetailResultUIModel == null) {
                throw new IllegalArgumentException("Argument \"result\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put(OnfidoLauncher.KEY_RESULT, stockDetailResultUIModel);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment setStockDetail(StockDetailUIModel stockDetailUIModel) {
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("stock_detail", stockDetailUIModel);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment setType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("type", instrumentTradingFlowTypeUI);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey(OnfidoLauncher.KEY_RESULT)) {
                StockDetailResultUIModel stockDetailResultUIModel = (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
                if (Parcelable.class.isAssignableFrom(StockDetailResultUIModel.class) || stockDetailResultUIModel == null) {
                    bundle.putParcelable(OnfidoLauncher.KEY_RESULT, (Parcelable) Parcelable.class.cast(stockDetailResultUIModel));
                } else if (Serializable.class.isAssignableFrom(StockDetailResultUIModel.class)) {
                    bundle.putSerializable(OnfidoLauncher.KEY_RESULT, (Serializable) Serializable.class.cast(stockDetailResultUIModel));
                } else {
                    throw new UnsupportedOperationException(StockDetailResultUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("stock_detail")) {
                StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) this.arguments.get("stock_detail");
                if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || stockDetailUIModel == null) {
                    bundle.putParcelable("stock_detail", (Parcelable) Parcelable.class.cast(stockDetailUIModel));
                } else if (Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                    bundle.putSerializable("stock_detail", (Serializable) Serializable.class.cast(stockDetailUIModel));
                } else {
                    throw new UnsupportedOperationException(StockDetailUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("type")) {
                InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("type");
                if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                    bundle.putParcelable("type", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
                } else {
                    if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                        bundle.putSerializable("type", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return R.id.action_instrumentDetailTradingFragment_to_instrumentDetailTradingResultFragment;
        }

        public StockDetailResultUIModel getResult() {
            return (StockDetailResultUIModel) this.arguments.get(OnfidoLauncher.KEY_RESULT);
        }

        public StockDetailUIModel getStockDetail() {
            return (StockDetailUIModel) this.arguments.get("stock_detail");
        }

        public InstrumentTradingFlowTypeUI getType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment = (ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment) obj;
            if (this.arguments.containsKey(OnfidoLauncher.KEY_RESULT) != actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.arguments.containsKey(OnfidoLauncher.KEY_RESULT)) {
                return false;
            }
            if (getResult() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getResult() != null : !getResult().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getResult())) {
                return false;
            }
            if (this.arguments.containsKey("stock_detail") != actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.arguments.containsKey("stock_detail")) {
                return false;
            }
            if (getStockDetail() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getStockDetail() != null : !getStockDetail().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getStockDetail())) {
                return false;
            }
            if (this.arguments.containsKey("type") != actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.arguments.containsKey("type")) {
                return false;
            }
            if (getType() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getType() == null : getType().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getType())) {
                return getActionId() == actionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment.getActionId();
            }
            return false;
        }

        public int hashCode() {
            return (((((((getResult() != null ? getResult().hashCode() : 0) + 31) * 31) + (getStockDetail() != null ? getStockDetail().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionInstrumentDetailTradingFragmentToInstrumentDetailTradingResultFragment(actionId=" + getActionId() + "){result=" + getResult() + ", stockDetail=" + getStockDetail() + ", type=" + getType() + StringSubstitutor.DEFAULT_VAR_END;
        }
    }

    /* loaded from: classes10.dex */
    public static class ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment implements NavDirections {
        private final HashMap arguments;

        private ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment(BigDecimal bigDecimal, StockDetailUIModel stockDetailUIModel, InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            hashMap.put("initial_limit_price", bigDecimal);
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("stock_detail", stockDetailUIModel);
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("type", instrumentTradingFlowTypeUI);
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment setInitialLimitPrice(BigDecimal bigDecimal) {
            this.arguments.put("initial_limit_price", bigDecimal);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment setStockDetail(StockDetailUIModel stockDetailUIModel) {
            if (stockDetailUIModel == null) {
                throw new IllegalArgumentException("Argument \"stock_detail\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("stock_detail", stockDetailUIModel);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment setType(InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI) {
            if (instrumentTradingFlowTypeUI == null) {
                throw new IllegalArgumentException("Argument \"type\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("type", instrumentTradingFlowTypeUI);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("initial_limit_price")) {
                BigDecimal bigDecimal = (BigDecimal) this.arguments.get("initial_limit_price");
                if (Parcelable.class.isAssignableFrom(BigDecimal.class) || bigDecimal == null) {
                    bundle.putParcelable("initial_limit_price", (Parcelable) Parcelable.class.cast(bigDecimal));
                } else if (Serializable.class.isAssignableFrom(BigDecimal.class)) {
                    bundle.putSerializable("initial_limit_price", (Serializable) Serializable.class.cast(bigDecimal));
                } else {
                    throw new UnsupportedOperationException(BigDecimal.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("stock_detail")) {
                StockDetailUIModel stockDetailUIModel = (StockDetailUIModel) this.arguments.get("stock_detail");
                if (Parcelable.class.isAssignableFrom(StockDetailUIModel.class) || stockDetailUIModel == null) {
                    bundle.putParcelable("stock_detail", (Parcelable) Parcelable.class.cast(stockDetailUIModel));
                } else if (Serializable.class.isAssignableFrom(StockDetailUIModel.class)) {
                    bundle.putSerializable("stock_detail", (Serializable) Serializable.class.cast(stockDetailUIModel));
                } else {
                    throw new UnsupportedOperationException(StockDetailUIModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("type")) {
                InstrumentTradingFlowTypeUI instrumentTradingFlowTypeUI = (InstrumentTradingFlowTypeUI) this.arguments.get("type");
                if (Parcelable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class) || instrumentTradingFlowTypeUI == null) {
                    bundle.putParcelable("type", (Parcelable) Parcelable.class.cast(instrumentTradingFlowTypeUI));
                } else {
                    if (Serializable.class.isAssignableFrom(InstrumentTradingFlowTypeUI.class)) {
                        bundle.putSerializable("type", (Serializable) Serializable.class.cast(instrumentTradingFlowTypeUI));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(InstrumentTradingFlowTypeUI.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return R.id.action_instrumentDetailTradingFragment_to_instrumentDetailLimitOrderFragment;
        }

        public BigDecimal getInitialLimitPrice() {
            return (BigDecimal) this.arguments.get("initial_limit_price");
        }

        public StockDetailUIModel getStockDetail() {
            return (StockDetailUIModel) this.arguments.get("stock_detail");
        }

        public InstrumentTradingFlowTypeUI getType() {
            return (InstrumentTradingFlowTypeUI) this.arguments.get("type");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment = (ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment) obj;
            if (this.arguments.containsKey("initial_limit_price") != actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.arguments.containsKey("initial_limit_price")) {
                return false;
            }
            if (getInitialLimitPrice() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getInitialLimitPrice() != null : !getInitialLimitPrice().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getInitialLimitPrice())) {
                return false;
            }
            if (this.arguments.containsKey("stock_detail") != actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.arguments.containsKey("stock_detail")) {
                return false;
            }
            if (getStockDetail() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getStockDetail() != null : !getStockDetail().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getStockDetail())) {
                return false;
            }
            if (this.arguments.containsKey("type") != actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.arguments.containsKey("type")) {
                return false;
            }
            if (getType() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getType() == null : getType().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getType())) {
                return getActionId() == actionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment.getActionId();
            }
            return false;
        }

        public int hashCode() {
            return (((((((getInitialLimitPrice() != null ? getInitialLimitPrice().hashCode() : 0) + 31) * 31) + (getStockDetail() != null ? getStockDetail().hashCode() : 0)) * 31) + (getType() != null ? getType().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionInstrumentDetailTradingFragmentToInstrumentDetailLimitOrderFragment(actionId=" + getActionId() + "){initialLimitPrice=" + getInitialLimitPrice() + ", stockDetail=" + getStockDetail() + ", type=" + getType() + StringSubstitutor.DEFAULT_VAR_END;
        }
    }

    /* loaded from: classes10.dex */
    public static class ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment implements NavDirections {
        private final HashMap arguments;

        private ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment(OrderExpiryConfigModel orderExpiryConfigModel, AssetTypeEntity assetTypeEntity) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (orderExpiryConfigModel == null) {
                throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("initialSelection", orderExpiryConfigModel);
            if (assetTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("assetType", assetTypeEntity);
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment setInitialSelection(OrderExpiryConfigModel orderExpiryConfigModel) {
            if (orderExpiryConfigModel == null) {
                throw new IllegalArgumentException("Argument \"initialSelection\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("initialSelection", orderExpiryConfigModel);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment setAssetType(AssetTypeEntity assetTypeEntity) {
            if (assetTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"assetType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("assetType", assetTypeEntity);
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("initialSelection")) {
                OrderExpiryConfigModel orderExpiryConfigModel = (OrderExpiryConfigModel) this.arguments.get("initialSelection");
                if (Parcelable.class.isAssignableFrom(OrderExpiryConfigModel.class) || orderExpiryConfigModel == null) {
                    bundle.putParcelable("initialSelection", (Parcelable) Parcelable.class.cast(orderExpiryConfigModel));
                } else if (Serializable.class.isAssignableFrom(OrderExpiryConfigModel.class)) {
                    bundle.putSerializable("initialSelection", (Serializable) Serializable.class.cast(orderExpiryConfigModel));
                } else {
                    throw new UnsupportedOperationException(OrderExpiryConfigModel.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("assetType")) {
                AssetTypeEntity assetTypeEntity = (AssetTypeEntity) this.arguments.get("assetType");
                if (Parcelable.class.isAssignableFrom(AssetTypeEntity.class) || assetTypeEntity == null) {
                    bundle.putParcelable("assetType", (Parcelable) Parcelable.class.cast(assetTypeEntity));
                } else {
                    if (Serializable.class.isAssignableFrom(AssetTypeEntity.class)) {
                        bundle.putSerializable("assetType", (Serializable) Serializable.class.cast(assetTypeEntity));
                        return bundle;
                    }
                    throw new UnsupportedOperationException(AssetTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return R.id.action_instrumentDetailTradingFragment_to_instrumentDetailExpireOrderFragment;
        }

        public OrderExpiryConfigModel getInitialSelection() {
            return (OrderExpiryConfigModel) this.arguments.get("initialSelection");
        }

        public AssetTypeEntity getAssetType() {
            return (AssetTypeEntity) this.arguments.get("assetType");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment = (ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment) obj;
            if (this.arguments.containsKey("initialSelection") != actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.arguments.containsKey("initialSelection")) {
                return false;
            }
            if (getInitialSelection() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.getInitialSelection() != null : !getInitialSelection().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.getInitialSelection())) {
                return false;
            }
            if (this.arguments.containsKey("assetType") != actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.arguments.containsKey("assetType")) {
                return false;
            }
            if (getAssetType() == null ? actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.getAssetType() == null : getAssetType().equals(actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.getAssetType())) {
                return getActionId() == actionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment.getActionId();
            }
            return false;
        }

        public int hashCode() {
            return (((((getInitialSelection() != null ? getInitialSelection().hashCode() : 0) + 31) * 31) + (getAssetType() != null ? getAssetType().hashCode() : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionInstrumentDetailTradingFragmentToInstrumentDetailExpireOrderFragment(actionId=" + getActionId() + "){initialSelection=" + getInitialSelection() + ", assetType=" + getAssetType() + StringSubstitutor.DEFAULT_VAR_END;
        }
    }

    /* loaded from: classes10.dex */
    public static class ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment implements NavDirections {
        private final HashMap arguments;

        private ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment(PortfolioTypeEntity portfolioTypeEntity, boolean z) {
            HashMap hashMap = new HashMap();
            this.arguments = hashMap;
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            hashMap.put("portfolioType", portfolioTypeEntity);
            hashMap.put("isRecurring", Boolean.valueOf(z));
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment setPortfolioType(PortfolioTypeEntity portfolioTypeEntity) {
            if (portfolioTypeEntity == null) {
                throw new IllegalArgumentException("Argument \"portfolioType\" is marked as non-null but was passed a null value.");
            }
            this.arguments.put("portfolioType", portfolioTypeEntity);
            return this;
        }

        public ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment setIsRecurring(boolean z) {
            this.arguments.put("isRecurring", Boolean.valueOf(z));
            return this;
        }

        @Override // androidx.navigation.NavDirections
        public Bundle getArguments() {
            Bundle bundle = new Bundle();
            if (this.arguments.containsKey("portfolioType")) {
                PortfolioTypeEntity portfolioTypeEntity = (PortfolioTypeEntity) this.arguments.get("portfolioType");
                if (Parcelable.class.isAssignableFrom(PortfolioTypeEntity.class) || portfolioTypeEntity == null) {
                    bundle.putParcelable("portfolioType", (Parcelable) Parcelable.class.cast(portfolioTypeEntity));
                } else if (Serializable.class.isAssignableFrom(PortfolioTypeEntity.class)) {
                    bundle.putSerializable("portfolioType", (Serializable) Serializable.class.cast(portfolioTypeEntity));
                } else {
                    throw new UnsupportedOperationException(PortfolioTypeEntity.class.getName() + " must implement Parcelable or Serializable or must be an Enum.");
                }
            }
            if (this.arguments.containsKey("isRecurring")) {
                bundle.putBoolean("isRecurring", ((Boolean) this.arguments.get("isRecurring")).booleanValue());
            }
            return bundle;
        }

        @Override // androidx.navigation.NavDirections
        public int getActionId() {
            return R.id.action_instrumentDetailTradingFragment_to_instrumentReviewOrderFragment;
        }

        public PortfolioTypeEntity getPortfolioType() {
            return (PortfolioTypeEntity) this.arguments.get("portfolioType");
        }

        public boolean getIsRecurring() {
            return ((Boolean) this.arguments.get("isRecurring")).booleanValue();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment = (ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment) obj;
            if (this.arguments.containsKey("portfolioType") != actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.arguments.containsKey("portfolioType")) {
                return false;
            }
            if (getPortfolioType() == null ? actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.getPortfolioType() == null : getPortfolioType().equals(actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.getPortfolioType())) {
                return this.arguments.containsKey("isRecurring") == actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.arguments.containsKey("isRecurring") && getIsRecurring() == actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.getIsRecurring() && getActionId() == actionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment.getActionId();
            }
            return false;
        }

        public int hashCode() {
            return (((((getPortfolioType() != null ? getPortfolioType().hashCode() : 0) + 31) * 31) + (getIsRecurring() ? 1 : 0)) * 31) + getActionId();
        }

        public String toString() {
            return "ActionInstrumentDetailTradingFragmentToInstrumentReviewOrderFragment(actionId=" + getActionId() + "){portfolioType=" + getPortfolioType() + ", isRecurring=" + getIsRecurring() + StringSubstitutor.DEFAULT_VAR_END;
        }
    }
}
