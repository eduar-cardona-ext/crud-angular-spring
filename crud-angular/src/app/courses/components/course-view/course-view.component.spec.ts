import { NO_ERRORS_SCHEMA } from '@angular/core';
import { ComponentFixture, TestBed, waitForAsync } from '@angular/core/testing';
import { MatButtonModule } from '@angular/material/button';
import { MatListModule } from '@angular/material/list';
import { MatSidenavModule } from '@angular/material/sidenav';
import { NoopAnimationsModule } from '@angular/platform-browser/animations';
import { ActivatedRoute } from '@angular/router';
import { YouTubePlayerModule } from '@angular/youtube-player';

import { coursesMock } from './../../services/courses.mock';
import { CourseViewComponent } from './course-view.component';

/* tslint:disable:no-unused-variable */
describe('CourseViewComponent', () => {
  let component: CourseViewComponent;
  let fixture: ComponentFixture<CourseViewComponent>;
  let activatedRouteMock: any;

  beforeEach(waitForAsync(() => {
    activatedRouteMock = {
      snapshot: {
        data: {
          course: coursesMock[0]
        }
      }
    };
    TestBed.configureTestingModule({
      providers: [{ provide: ActivatedRoute, useValue: activatedRouteMock }],
      imports: [
        CourseViewComponent,
        NoopAnimationsModule,
        MatSidenavModule,
        MatButtonModule,
        MatListModule,
        YouTubePlayerModule
      ],
      schemas: [NO_ERRORS_SCHEMA]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CourseViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  it('should load course from route data on init', () => {
    expect(component.course).toEqual(coursesMock[0]);
  });

  it('should set selectedLesson to first lesson on init', () => {
    expect(component.selectedLesson).toEqual(coursesMock[0].lessons![0]);
  });

  it('should change selectedLesson when display is called', () => {
    const newLesson = { _id: '2', name: 'Lesson 2', youtubeUrl: 'xyz123abc45' };
    component.display(newLesson);
    expect(component.selectedLesson).toEqual(newLesson);
  });

  it('should return true when displaySelectedLesson is called with selected lesson', () => {
    const selectedLesson = component.selectedLesson;
    expect(component.displaySelectedLesson(selectedLesson)).toBeTrue();
  });

  it('should return false when displaySelectedLesson is called with different lesson', () => {
    const differentLesson = { _id: '99', name: 'Different Lesson', youtubeUrl: 'different123' };
    expect(component.displaySelectedLesson(differentLesson)).toBeFalse();
  });

  it('should update video dimensions on resize', () => {
    component.onResize();
    expect(component.videoWidth).toBeDefined();
    expect(component.videoHeight).toBeDefined();
    expect(component.videoHeight).toBe(component.videoWidth * 0.6);
  });
});
