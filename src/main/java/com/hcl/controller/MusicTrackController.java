package com.hcl.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hcl.entity.MusicTrack;
import com.hcl.service.MusicTrackService;

@RestController
@RequestMapping("/music/platform/v1/tracks")
public class MusicTrackController {

	@Autowired
	private MusicTrackService service;
	
	@PostMapping("/")
	public ResponseEntity<MusicTrack> createMusicTrack(@RequestBody MusicTrack musicTrack) {
		return new ResponseEntity<MusicTrack>(service.createMusicTrack(musicTrack), HttpStatus.CREATED);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<MusicTrack>> getAllMusicTracks() {
		return new ResponseEntity<List<MusicTrack>>(service.getAllMusicTracks(), HttpStatus.OK);
	}
	
	@DeleteMapping("/{trackId}")
	public ResponseEntity<Void> deleteMusicTrackById(@PathVariable Long trackId) {
		service.deleteMusicTrackById(trackId);
		return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
	}
	
	@GetMapping("/sorted")
	public ResponseEntity<List<MusicTrack>> getMusicTracksSortedByTitle() {
		return new ResponseEntity<List<MusicTrack>>(service.getMusicTracksSortedByTitle(), HttpStatus.OK);
	}
}
