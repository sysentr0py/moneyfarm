package com.moneyfarm.core.facilities.implementations;

import android.content.ContentResolver;
import android.content.res.Configuration;
import android.net.Uri;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.moneyfarm.core.facilities.tracking.ITrackableEvent;
import com.moneyfarm.core.facilities.tracking.ITracker;
import com.moneyfarm.core.facilities.tracking.TrackableScreen;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.data.network.model.MfError;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.rudderstack.android.sdk.core.MessageType;
import io.sentry.SentryBaseEvent;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirebaseFacility.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rH\u0016J\u001a\u0010\u000f\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0018\u0010\u001e\u001a\u00020\u00072\u000e\u0010\u001f\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0016J\u0010\u0010\"\u001a\u00020\u00072\u0006\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0007H\u0016J\u0012\u0010&\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020'H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/FirebaseFacility;", "Lcom/moneyfarm/core/facilities/tracking/ITracker;", "<init>", "()V", "lastScreen", "", "trackScreen", "", MessageType.SCREEN, "Lcom/moneyfarm/core/facilities/tracking/TrackableScreen;", "screenId", "description", "extras", "", "", "trackUser", SentryBaseEvent.JsonKeys.USER, "Lcom/moneyfarm/domain/entities/user/UserEntity;", "isNew", "", "trackEvent", "event", "Lcom/moneyfarm/core/facilities/tracking/ITrackableEvent;", "trackLog", "level", "", "text", "trackError", "error", "Lcom/moneyfarm/data/network/model/MfError;", "trackException", "throwable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "trackDeeplink", "uri", "Landroid/net/Uri;", "reset", "trackErrorMfErrorEntity", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes9.dex */
public final class FirebaseFacility implements ITracker {

    @Deprecated
    public static final String META_LAST_SCREEN = "last_screen";
    private String lastScreen;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: FirebaseFacility.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MfError.TYPE.values().length];
            try {
                iArr[MfError.TYPE.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MfError.TYPE.Canceled.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MfError.TYPE.ConnectionError.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MfError.TYPE.AlreadyRegistered.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MfError.TYPE.Offline.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MfError.TYPE.InvalidUser.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[MfError.TYPE.RequestTimeout.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[MfError.TYPE.ServerMaintenance.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[MfError.TYPE.AuthenticationFailed.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[MfError.TYPE.BadRequest.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[MfError.TYPE.ApplicationError.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[MfError.TYPE.EmailValidationFailed.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[MfError.TYPE.InvalidPromoCode.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[MfError.TYPE.TooManyAttempts.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[MfError.TYPE.PasswordResetRequiredNoRecentLogin.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[MfError.TYPE.PasswordResetRequiredDataBreach.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[MfError.TYPE.PasswordResetRequired.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[MfError.TYPE.SuspiciousSignup.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[MfError.TYPE.MfaRequired.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[MfError.TYPE.DeveloperError.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[MfError.TYPE.InternalServerError.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[MfError.TYPE.ParsingError.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[MfError.TYPE.NotFound.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[MfError.TYPE.UnexpectedAuthenticationError.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[MfError.TYPE.UnknownServerError.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void reset() {
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackDeeplink(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackEvent(ITrackableEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackLog(int level, String text) {
    }

    public FirebaseFacility() {
        FirebaseCrashlytics.getInstance().setCrashlyticsCollectionEnabled(true);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public Map<String, Object> getDeviceConfig(Configuration configuration, ContentResolver contentResolver, PreferencesManager preferencesManager) {
        return super.getDeviceConfig(configuration, contentResolver, preferencesManager);
    }

    /* compiled from: FirebaseFacility.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/moneyfarm/core/facilities/implementations/FirebaseFacility$Companion;", "", "<init>", "()V", "META_LAST_SCREEN", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackScreen(TrackableScreen screen, String screenId, String description, Map<String, ? extends Object> extras) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        String name = screen.name();
        if (screenId != null) {
            name = name + "_" + screenId;
        }
        if (Intrinsics.areEqual(name, this.lastScreen)) {
            return;
        }
        this.lastScreen = name;
        FirebaseCrashlytics.getInstance().setCustomKey(MessageType.SCREEN, name);
        FirebaseCrashlytics.getInstance().log("[SCREEN]: " + name);
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackUser(UserEntity user, boolean isNew) {
        if (user == null) {
            return;
        }
        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
        String externalId = user.getExternalId();
        if (externalId == null) {
            externalId = user.getId();
        }
        firebaseCrashlytics.setUserId(externalId);
        FirebaseCrashlytics.getInstance().setCustomKey("platform", user.getPlatform().name());
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackError(MfError error) {
        if (error == null) {
            return;
        }
        switch (WhenMappings.$EnumSwitchMapping$0[error.getType().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return;
            case 10:
                String[] errorsDescriptions = error.getErrorsDescriptions();
                if (errorsDescriptions != null) {
                    int length = errorsDescriptions.length;
                    return;
                }
                return;
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
                FirebaseCrashlytics.getInstance().log("[ERROR]: " + error);
                String str = this.lastScreen;
                if (str != null) {
                    FirebaseCrashlytics.getInstance().setCustomKey(META_LAST_SCREEN, str);
                }
                FirebaseCrashlytics.getInstance().recordException(MfError.INSTANCE.toThrowable(error));
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackException(Exception throwable) {
        if (throwable != null) {
            FirebaseCrashlytics.getInstance().recordException(throwable);
        }
    }

    @Override // com.moneyfarm.core.facilities.tracking.ITracker
    public void trackErrorMfErrorEntity(MfErrorEntity error) {
        if ((error instanceof MfErrorEntity.ApplicationError) || (error instanceof MfErrorEntity.InternalServerError) || (error instanceof MfErrorEntity.ParsingError) || (error instanceof MfErrorEntity.RequestTimeout) || (error instanceof MfErrorEntity.UnknownServerError) || (error instanceof MfErrorEntity.NotFound) || Intrinsics.areEqual(error, MfErrorEntity.IncompatiblePortfolio.INSTANCE) || (error instanceof MfErrorEntity.Undefined) || (error instanceof MfErrorEntity.MalformedContractException)) {
            trackError(error);
            return;
        }
        if (error instanceof MfErrorEntity.BadRequest) {
            String errorMessage = ((MfErrorEntity.BadRequest) error).getErrorMessage();
            if (errorMessage == null || errorMessage.length() <= 0) {
                return;
            }
            trackError(error);
            return;
        }
        if (error instanceof MfErrorEntity.SerializationError) {
            trackError(error);
            return;
        }
        if (!(error instanceof MfErrorEntity.AlreadyRegistered) && !(error instanceof MfErrorEntity.AuthenticationFailed) && !(error instanceof MfErrorEntity.EmailValidationFailed) && !(error instanceof MfErrorEntity.MfaAuthorizationPending) && !(error instanceof MfErrorEntity.MfaAuthorizationRequired) && !(error instanceof MfErrorEntity.PasswordResetRequired) && !(error instanceof MfErrorEntity.PasswordResetRequiredDataBreach) && !(error instanceof MfErrorEntity.PasswordResetRequiredNoRecentLogin) && !(error instanceof MfErrorEntity.ServerMaintenance) && !(error instanceof MfErrorEntity.SuspiciousSignup) && !(error instanceof MfErrorEntity.TooManyAttempts) && !(error instanceof MfErrorEntity.Canceled) && !Intrinsics.areEqual(error, MfErrorEntity.EmptyError.INSTANCE) && !(error instanceof MfErrorEntity.Offline) && error != null) {
            throw new NoWhenBranchMatchedException();
        }
    }

    private final void trackError(MfErrorEntity error) {
        String str = this.lastScreen;
        if (str != null) {
            FirebaseCrashlytics.getInstance().setCustomKey(META_LAST_SCREEN, str);
        }
        FirebaseCrashlytics.getInstance().recordException(error.getThrowable());
    }
}
