package com.moneyfarm.sections.dashboard.shared.viewholders;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.compose.DialogNavigator;
import coil3.ImageLoader;
import coil3.SingletonImageLoader;
import coil3.request.ErrorResult;
import coil3.request.ImageRequest;
import coil3.request.ImageRequestsKt;
import coil3.request.ImageRequests_androidKt;
import coil3.request.SuccessResult;
import com.moneyfarm.MfAbsFragment;
import com.moneyfarm.R;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.entities.CuratedContentEntity;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.data.network.client.MfClientManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.databinding.EntryInvestmentsInAppCuratedContentBinding;
import com.moneyfarm.databinding.UiComponentScrollableBannerBinding;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.ScrollableBanner;
import com.moneyfarm.ui.ButtonSimple;
import com.salesforce.marketingcloud.messages.iam.j;
import io.sentry.protocol.Request;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ViewHolderBannerCuratedContent.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rJ;\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u00072!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002JO\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u000b0\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerCuratedContent;", "Lcom/moneyfarm/sections/dashboard/shared/viewholders/ViewHolderBannerAbs;", "view", "Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;", "dataManager", "Lcom/moneyfarm/core/Datamanager;", Request.JsonKeys.FRAGMENT, "Lcom/moneyfarm/MfAbsFragment;", "<init>", "(Lcom/moneyfarm/databinding/UiComponentScrollableBannerBinding;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/MfAbsFragment;)V", "bind", "", "item", "Lcom/moneyfarm/sections/dashboard/shared/models/ScrollableBanner$CuratedContentBanner;", "showItem", "Lcom/moneyfarm/core/entities/CuratedContentEntity;", "onContentRemoved", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "removeItem", "trackType", "Lcom/moneyfarm/core/facilities/tracking/TrackableEvent$CuratedContent$Type;", DialogNavigator.NAME, "Lcom/moneyfarm/dialogs/BottomSheetDialog;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ViewHolderBannerCuratedContent extends ViewHolderBannerAbs {
    public static final int $stable = 8;
    private final Datamanager dataManager;
    private final MfAbsFragment fragment;
    private final UiComponentScrollableBannerBinding view;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolderBannerCuratedContent(UiComponentScrollableBannerBinding view, Datamanager dataManager, MfAbsFragment fragment) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataManager, "dataManager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.view = view;
        this.dataManager = dataManager;
        this.fragment = fragment;
    }

    public final void bind(final ScrollableBanner.CuratedContentBanner item) {
        Intrinsics.checkNotNullParameter(item, "item");
        UiComponentScrollableBannerBinding uiComponentScrollableBannerBinding = this.view;
        uiComponentScrollableBannerBinding.bannerText.setText(item.getTitle());
        ImageView bannerIcon = uiComponentScrollableBannerBinding.bannerIcon;
        Intrinsics.checkNotNullExpressionValue(bannerIcon, "bannerIcon");
        m18617setIconDTYt6Es(bannerIcon, MfSSmithersKey.INSTANCE.m13327getDashboardCuratedContentBannerImagePathJxLJQgU());
        uiComponentScrollableBannerBinding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderBannerCuratedContent.bind$lambda$2$lambda$0(ViewHolderBannerCuratedContent.this, item, view);
            }
        });
        uiComponentScrollableBannerBinding.bannerClose.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewHolderBannerCuratedContent.bind$lambda$2$lambda$1(ViewHolderBannerCuratedContent.this, item, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$lambda$0(ViewHolderBannerCuratedContent viewHolderBannerCuratedContent, ScrollableBanner.CuratedContentBanner curatedContentBanner, View view) {
        viewHolderBannerCuratedContent.showItem(curatedContentBanner.getCuratedContentEntity(), viewHolderBannerCuratedContent.fragment, curatedContentBanner.getOnDismiss());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bind$lambda$2$lambda$1(ViewHolderBannerCuratedContent viewHolderBannerCuratedContent, ScrollableBanner.CuratedContentBanner curatedContentBanner, View view) {
        viewHolderBannerCuratedContent.removeItem(curatedContentBanner.getCuratedContentEntity(), TrackableEvent.CuratedContent.Type.Dismissed, viewHolderBannerCuratedContent.fragment, null, curatedContentBanner.getOnDismiss());
    }

    private final void showItem(final CuratedContentEntity item, final MfAbsFragment fragment, final Function1<? super CuratedContentEntity, Unit> onContentRemoved) {
        Trackers.INSTANCE.trackEvent(new TrackableEvent.CuratedContent(item.getId(), TrackableEvent.CuratedContent.Type.Viewed));
        final EntryInvestmentsInAppCuratedContentBinding inflate = EntryInvestmentsInAppCuratedContentBinding.inflate(LayoutInflater.from(this.itemView.getContext()), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        String imageUrl = item.getImageUrl();
        if (imageUrl != null && !StringsKt.isBlank(imageUrl)) {
            Context context = inflate.inAppImage.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ImageLoader imageLoader = SingletonImageLoader.get(context);
            Context context2 = inflate.inAppImage.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ImageRequest.Builder data = new ImageRequest.Builder(context2).data(item.getImageUrl());
            ImageView inAppImage = inflate.inAppImage;
            Intrinsics.checkNotNullExpressionValue(inAppImage, "inAppImage");
            imageLoader.enqueue(ImageRequests_androidKt.error(ImageRequests_androidKt.placeholder(ImageRequestsKt.crossfade(ImageRequests_androidKt.target(data, inAppImage), true), R.drawable.ic_moneyfarm_logo_no_txt), R.drawable.ic_moneyfarm_logo_no_txt).listener(new ImageRequest.Listener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$showItem$1
                @Override // coil3.request.ImageRequest.Listener
                public void onCancel(ImageRequest imageRequest) {
                    super.onCancel(imageRequest);
                }

                @Override // coil3.request.ImageRequest.Listener
                public void onError(ImageRequest imageRequest, ErrorResult errorResult) {
                    super.onError(imageRequest, errorResult);
                }

                @Override // coil3.request.ImageRequest.Listener
                public void onStart(ImageRequest imageRequest) {
                    super.onStart(imageRequest);
                }

                @Override // coil3.request.ImageRequest.Listener
                public void onSuccess(ImageRequest request, SuccessResult result) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(result, "result");
                    super.onSuccess(request, result);
                    EntryInvestmentsInAppCuratedContentBinding.this.inAppImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
                }
            }).build());
            inflate.inAppImageWrapper.setVisibility(0);
        } else {
            inflate.inAppImageWrapper.setVisibility(8);
        }
        inflate.inAppTitle.setText(item.getTitle());
        inflate.inAppText.setText(item.getBody());
        final BottomSheetDialog customView = new BottomSheetDialog().showEmpty(fragment).setCustomView(root, Integer.valueOf(R.dimen.CommonMargin0));
        final CuratedContentEntity.Cta primaryCta = item.getPrimaryCta();
        if (primaryCta != null) {
            ButtonSimple.setText$default(inflate.inAppCtaPrimary, primaryCta.getText(), false, 2, null);
            inflate.inAppCtaPrimary.setVisibility(0);
            inflate.inAppCtaPrimary.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderBannerCuratedContent.showItem$lambda$4$lambda$3(BottomSheetDialog.this, item, fragment, primaryCta, this, onContentRemoved, view);
                }
            });
        } else {
            inflate.inAppCtaPrimary.setVisibility(8);
        }
        if (item.getSecondaryCta() != null) {
            inflate.inAppCtaSecondary.setStyle(ButtonSimple.Style.Secondary.INSTANCE);
            ButtonSimple.setText$default(inflate.inAppCtaSecondary, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13321getDashboardActionCardDefaultSecondaryTextJxLJQgU(), new MfSParam[0]), false, 2, null);
            inflate.inAppCtaSecondary.setVisibility(0);
            inflate.inAppCtaSecondary.setOnClickListener(new View.OnClickListener() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewHolderBannerCuratedContent.showItem$lambda$7$lambda$6(ViewHolderBannerCuratedContent.this, item, fragment, customView, onContentRemoved, view);
                }
            });
            return;
        }
        inflate.inAppCtaSecondary.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showItem$lambda$4$lambda$3(BottomSheetDialog bottomSheetDialog, CuratedContentEntity curatedContentEntity, MfAbsFragment mfAbsFragment, CuratedContentEntity.Cta cta, ViewHolderBannerCuratedContent viewHolderBannerCuratedContent, Function1 function1, View view) {
        bottomSheetDialog.dismiss();
        Trackers.INSTANCE.trackEvent(new TrackableEvent.CuratedContent(curatedContentEntity.getId(), TrackableEvent.CuratedContent.Type.Clicked));
        AppRouter.handleUri$default(mfAbsFragment.getAppRouter(), mfAbsFragment.getActivity(), Uri.parse(cta.getUrl()), true, false, 8, null);
        viewHolderBannerCuratedContent.removeItem(curatedContentEntity, null, mfAbsFragment, bottomSheetDialog, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showItem$lambda$7$lambda$6(ViewHolderBannerCuratedContent viewHolderBannerCuratedContent, CuratedContentEntity curatedContentEntity, MfAbsFragment mfAbsFragment, BottomSheetDialog bottomSheetDialog, Function1 function1, View view) {
        viewHolderBannerCuratedContent.removeItem(curatedContentEntity, TrackableEvent.CuratedContent.Type.Snoozed, mfAbsFragment, bottomSheetDialog, function1);
    }

    private final void removeItem(final CuratedContentEntity item, final TrackableEvent.CuratedContent.Type trackType, final MfAbsFragment fragment, final BottomSheetDialog dialog, final Function1<? super CuratedContentEntity, Unit> onContentRemoved) {
        fragment.setLoading(true);
        this.dataManager.patchCuratedContent(fragment.getActivity(), item.getId(), MapsKt.mutableMapOf(TuplesKt.to(j.g, true)), new MfClientManager.MFCallback<Unit>() { // from class: com.moneyfarm.sections.dashboard.shared.viewholders.ViewHolderBannerCuratedContent$removeItem$1
            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onResponse(Unit response) {
                MfAbsFragment.this.setLoading(false);
                TrackableEvent.CuratedContent.Type type = trackType;
                if (type != null) {
                    Trackers.INSTANCE.trackEvent(new TrackableEvent.CuratedContent(item.getId(), type));
                }
                BottomSheetDialog bottomSheetDialog = dialog;
                if (bottomSheetDialog != null) {
                    bottomSheetDialog.dismiss();
                }
                onContentRemoved.invoke(item);
            }

            @Override // com.moneyfarm.data.network.client.MfClientManager.MFCallback
            public void onFailure(MfError error) {
                MfAbsFragment.this.setLoading(false);
            }
        });
    }
}
